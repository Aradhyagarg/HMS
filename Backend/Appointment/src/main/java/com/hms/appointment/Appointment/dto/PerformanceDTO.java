package com.hms.appointment.Appointment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerformanceDTO {
    private Long doctorId;
    private Long totalAppointments;
    private Long completedAppointments;
    private Long pendingAppointments;
    private Long cancelledAppointments;
}
