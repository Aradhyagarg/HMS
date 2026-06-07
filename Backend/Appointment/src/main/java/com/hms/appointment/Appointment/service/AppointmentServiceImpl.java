package com.hms.appointment.Appointment.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hms.appointment.Appointment.clients.ProfileClient;
import com.hms.appointment.Appointment.dto.AppointmentDTO;
import com.hms.appointment.Appointment.dto.AppointmentDetails;
import com.hms.appointment.Appointment.dto.DoctorDTO;
import com.hms.appointment.Appointment.dto.PatientDTO;
import com.hms.appointment.Appointment.dto.Status;
import com.hms.appointment.Appointment.entity.Appointment;
import com.hms.appointment.Appointment.exception.HmsException;
import com.hms.appointment.Appointment.repository.AppointmentRepository;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private ProfileClient profileClient;

    @Autowired
    private NotificationService notificationService;

    @Override
    public Long scheduleAppointment(AppointmentDTO appointmentDTO) throws HmsException {
        Boolean doctorExists = profileClient.profileDoctorExists(appointmentDTO.getDoctorId());
        if (doctorExists == null || !doctorExists) {
            throw new HmsException("DOCTOR_NOT_EXISTS");
        }

        Boolean patientExists = profileClient.profilePatientExists(appointmentDTO.getPatientId());
        if (patientExists == null || !patientExists) {
            throw new HmsException("PATIENT_NOT_EXISTS");
        }

        appointmentDTO.setStatus(Status.SCHEDULED);
        Appointment saved = appointmentRepository.save(appointmentDTO.toEntity());
        
        // Notify Doctor
        notificationService.createNotification(saved.getDoctorId(), 
            "New appointment scheduled for " + saved.getAppointmentTime());
        // Notify Patient
        notificationService.createNotification(saved.getPatientId(), 
            "Successfully booked your appointment for " + saved.getAppointmentTime());

        return saved.getId();
    }

    @Override
    public Long bookSmartAppointment(com.hms.appointment.Appointment.dto.SmartBookingRequest request)
            throws HmsException {
        Boolean patientExists = profileClient.profilePatientExists(request.getPatientId());
        if (patientExists == null || !patientExists) {
            throw new HmsException("PATIENT_NOT_EXISTS");
        }

        // 1. Fetch available doctors based on specialization
        java.util.List<DoctorDTO> availableDoctors = profileClient.getDoctorsBySpecialization(request.getIssue());

        if (availableDoctors == null || availableDoctors.isEmpty()) {
            throw new HmsException("NO_DOCTOR_AVAILABLE_FOR_ISSUE");
        }

        DoctorDTO selectedDoctor = null;
        long minPendingAppointments = Long.MAX_VALUE;

        // 2. Iterate and find the least busy doctor at the requested time
        for (DoctorDTO doctor : availableDoctors) {
            // Check if this doctor already has an appointment at this exact time (avoid
            // double booking)
            Long overlappingAppointments = appointmentRepository.countByDoctorIdAndAppointmentTime(doctor.getId(),
                    request.getAppointmentTime());
            if (overlappingAppointments > 0) {
                continue; // Doctor is busy at this specific time
            }

            // Calculate how busy they are overall (counting SCHEDULED appointments)
            Long pendingAppts = appointmentRepository.countByDoctorIdAndStatus(doctor.getId(), Status.SCHEDULED);
            if (pendingAppts < minPendingAppointments) {
                minPendingAppointments = pendingAppts;
                selectedDoctor = doctor;
            }
        }

        if (selectedDoctor == null) {
            throw new HmsException("NO_DOCTOR_AVAILABLE_AT_REQUESTED_TIME");
        }

        // 3. Create and save the appointment
        Appointment appointment = new Appointment();
        appointment.setPatientId(request.getPatientId());
        appointment.setDoctorId(selectedDoctor.getId());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setStatus(Status.SCHEDULED);
        appointment.setReason(request.getReason());
        appointment.setNotes(request.getNotes());

        Appointment saved = appointmentRepository.save(appointment);
        
        // Notify Doctor
        notificationService.createNotification(saved.getDoctorId(), 
            "New SMART appointment scheduled for " + saved.getAppointmentTime());
        // Notify Patient
        notificationService.createNotification(saved.getPatientId(), 
            "SMART Booking Confirmed for " + saved.getAppointmentTime());

        return saved.getId();
    }

    @Override
    public void cancelAppointment(Long appointmentId) throws HmsException {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new HmsException("APPOINTMENT_NOT_FOUND"));
        if (appointment.getStatus().equals(Status.CANCELLED)) {
            throw new HmsException("APPOINTMENT_ALREADY_CANCELLED");
        }
        appointment.setStatus(Status.CANCELLED);
        appointmentRepository.save(appointment);
    }

    @Override
    public AppointmentDTO getAppointmentDetails(Long appointmentId) throws HmsException {
        return appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new HmsException("APPOINTMENT_NOT_FOUND")).toDTO();
    }

    @Override
    public void completeAppointment(Long appointmentId) throws HmsException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'completeAppointment'");
    }

    @Override
    public void rescheduleAppointment(Long appointmentId, String newDateTime) throws HmsException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'rescheduleAppointment'");
    }

    @Override
    public AppointmentDetails getAppointmentDetailsWithName(Long appointmentId) throws HmsException {
        AppointmentDTO appointmentDTO = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new HmsException("APPOINTMENT_NOT_FOUND")).toDTO();
        DoctorDTO doctorDTO = profileClient.getDoctorById(appointmentDTO.getDoctorId());
        PatientDTO patientDTO = profileClient.getPatientById(appointmentDTO.getPatientId());
        return new AppointmentDetails(
                appointmentDTO.getId(),
                appointmentDTO.getPatientId(),
                patientDTO.getName(),
                patientDTO.getEmail(),
                patientDTO.getPhone(),
                appointmentDTO.getDoctorId(),
                doctorDTO.getName(),
                appointmentDTO.getAppointmentTime(),
                appointmentDTO.getStatus(),
                appointmentDTO.getReason(),
                appointmentDTO.getNotes());
    }

    @Override
    public java.util.List<AppointmentDTO> getAllAppointments() throws HmsException {
        java.util.List<AppointmentDTO> appointmentDTOs = new java.util.ArrayList<>();
        appointmentRepository.findAll().forEach(app -> appointmentDTOs.add(app.toDTO()));
        return appointmentDTOs;
    }

    @Override
    public java.util.List<AppointmentDTO> getPatientAppointments(Long patientId) throws HmsException {
        java.util.List<AppointmentDTO> appointmentDTOs = new java.util.ArrayList<>();
        appointmentRepository.findByPatientId(patientId).forEach(app -> appointmentDTOs.add(app.toDTO()));
        return appointmentDTOs;
    }

    @Override
    public java.util.List<AppointmentDTO> getDoctorAppointments(Long doctorId) throws HmsException {
        java.util.List<AppointmentDTO> appointmentDTOs = new java.util.ArrayList<>();
        appointmentRepository.findByDoctorId(doctorId).forEach(app -> appointmentDTOs.add(app.toDTO()));
        return appointmentDTOs;
    }

    @Override
    public com.hms.appointment.Appointment.dto.PerformanceDTO getDoctorPerformance(Long doctorId) throws HmsException {
        Long total = appointmentRepository.countByDoctorId(doctorId);
        Long completed = appointmentRepository.countByDoctorIdAndStatus(doctorId, Status.COMPLETED);
        Long pending = appointmentRepository.countByDoctorIdAndStatus(doctorId, Status.SCHEDULED);
        Long cancelled = appointmentRepository.countByDoctorIdAndStatus(doctorId, Status.CANCELLED);
        return new com.hms.appointment.Appointment.dto.PerformanceDTO(doctorId, total, completed, pending, cancelled);
    }

    @Override
    public List<AppointmentDetails> getAllAppointmentsByPatientId(Long patientId) throws HmsException {
        PatientDTO patientDTO = profileClient.getPatientById(patientId);
        return appointmentRepository.findAllbyPatientId(patientId)
                .stream()
                .map(appointment -> {
                    DoctorDTO doctorDTO = profileClient.getDoctorById(appointment.getDoctorId());
                    appointment.setDoctorName(doctorDTO.getName());
                    appointment.setPatientName(patientDTO.getName());
                    appointment.setPatientEmail(patientDTO.getEmail());
                    appointment.setPatientPhone(patientDTO.getPhone());
                    return appointment;
                })
                .toList();
    }

    @Override
    public List<AppointmentDetails> getAllAppointmentsByDoctorId(Long doctorId) throws HmsException {
        DoctorDTO doctorDTO = profileClient.getDoctorById(doctorId);
        return appointmentRepository.findAllByDoctorId(doctorId)
                .stream()
                .map(appointment -> {
                    PatientDTO patientDTO = profileClient.getPatientById(appointment.getPatientId());
                    appointment.setPatientName(patientDTO.getName());
                    appointment.setPatientEmail(patientDTO.getEmail());
                    appointment.setPatientPhone(patientDTO.getPhone());
                    appointment.setDoctorName(doctorDTO.getName());
                    return appointment;
                })
                .toList();
    }

    @Override
    public List<AppointmentDetails> getAllAppointmentsDetailed() throws HmsException {
        java.util.List<Appointment> appointments = new java.util.ArrayList<>();
        appointmentRepository.findAll().forEach(appointments::add);
        
        return appointments.stream()
                .map(appointment -> {
                    try {
                        DoctorDTO doctorDTO = profileClient.getDoctorById(appointment.getDoctorId());
                        PatientDTO patientDTO = profileClient.getPatientById(appointment.getPatientId());
                        return new AppointmentDetails(
                                appointment.getId(),
                                appointment.getPatientId(),
                                patientDTO.getName(),
                                patientDTO.getEmail(),
                                patientDTO.getPhone(),
                                appointment.getDoctorId(),
                                doctorDTO.getName(),
                                appointment.getAppointmentTime(),
                                appointment.getStatus(),
                                appointment.getReason(),
                                appointment.getNotes()
                        );
                    } catch (Exception e) {
                        // Fallback if profile fetching fails for one record
                        return new AppointmentDetails(
                                appointment.getId(),
                                appointment.getPatientId(),
                                "Unknown Patient", null, null,
                                appointment.getDoctorId(),
                                "Unknown Doctor",
                                appointment.getAppointmentTime(),
                                appointment.getStatus(),
                                appointment.getReason(),
                                appointment.getNotes()
                        );
                    }
                })
                .toList();
    }
}
