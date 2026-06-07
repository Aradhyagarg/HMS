package com.hms.appointment.Appointment.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import com.hms.appointment.Appointment.dto.ApRecordDTO;
import com.hms.appointment.Appointment.entity.ApRecord;
import com.hms.appointment.Appointment.exception.HmsException;
import com.hms.appointment.Appointment.repository.ApRecordRepository;
import com.hms.appointment.Appointment.utility.StringListConverter;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ApRecordServiceImpl implements ApRecordService {

    private final ApRecordRepository apRecordRepository;
    private final PrescriptionService prescriptionService;

    @Override
    public Long createApRecord(ApRecordDTO request) throws HmsException {
        // TODO Auto-generated method stub
        Optional<ApRecord> existingRecord = apRecordRepository.findByAppointment_Id(request.getAppointmentId());
        if(existingRecord.isPresent()){
            throw new HmsException("APPOINTMENT_RECORD_ALREADY_EXISTS");
        }
        Long id = apRecordRepository.save(request.toEntity()).getId();
        if(request.getPrescription() != null) {
            request.getPrescription().setAppointmentId(request.getAppointmentId());
            prescriptionService.savePrescription(request.getPrescription());
        }
        return id;
        //throw new UnsupportedOperationException("Unimplemented method 'createApRecord'");
    }

    @Override
    public void updateApiRecord(ApRecordDTO request) throws HmsException {
        // TODO Auto-generated method stub
        ApRecord existing = apRecordRepository.findById(request.getId())
                .orElseThrow(() -> new HmsException("APPOINTMENT_RECORD_NOT_FOUND"));
        existing.setNotes(request.getNotes());
        existing.setDiagnosis(request.getDiagnosis());
        existing.setFollowUpDate(request.getFollowUpDate());
        existing.setSymptoms(StringListConverter.convertListToString(request.getSymptoms()));
        existing.setTests(StringListConverter.convertListToString(request.getTests()));
        existing.setReferral(request.getReferral());
        apRecordRepository.save(existing);
        // throw new UnsupportedOperationException("Unimplemented method
        // 'updateApiRecord'");
    }

    @Override
    public ApRecordDTO getApRecordByAppointmentById(Long appointmentId) throws HmsException {
        // TODO Auto-generated method stub
        return apRecordRepository.findByAppointment_Id(appointmentId)
                .orElseThrow(() -> new HmsException("APPOINTMENT_RECORD_NOT_FOUND")).toDTO();
        // throw new UnsupportedOperationException("Unimplemented method
        // 'getApRecordByAppointmentById'");
    }

    @Override
    public ApRecordDTO getApRecordById(Long recordId) throws HmsException {
        // TODO Auto-generated method stub
        return apRecordRepository.findById(recordId).orElseThrow(() -> new HmsException("APPOINTMENT_RECORD_NOT_FOUND"))
                .toDTO();
        // throw new UnsupportedOperationException("Unimplemented method
        // 'getApRecordById'");
    }

    @Override
    public ApRecordDTO getApRecordDetailsByAppointmentId(Long appointmentId) throws HmsException {
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'getApRecordDetailsByAppointmentId'");
        ApRecordDTO record = apRecordRepository.findByAppointment_Id(appointmentId)
                .orElseThrow(() -> new HmsException("APPOINTMENT_RECORD_NOT_FOUND")).toDTO();
        record.setPrescription(prescriptionService.getPrescriptionByAppointmentId(appointmentId));
        return record;
    }

}
