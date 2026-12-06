
package com.diabetescare.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.Appointment;
import com.diabetescare.repository.AppointmentRepository;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;

    public AppointmentController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @PostMapping
    public ResponseEntity<?> createAppointment(@RequestBody Appointment appointment) {
        if (appointment.getPatientId() == null
                || appointment.getPatientName() == null
                || appointment.getPatientName().isBlank()
                || appointment.getAppointmentDate() == null
                || appointment.getAppointmentTime() == null
                || appointment.getConsultationType() == null
                || appointment.getConsultationMode() == null) {
            return ResponseEntity.badRequest().body("Please provide all required appointment details.");
        }

        if (appointment.getStatus() == null || appointment.getStatus().isBlank()) {
            appointment.setStatus("Upcoming");
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(appointmentRepository.save(appointment));
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository
                .findAllByOrderByAppointmentDateAscAppointmentTimeAsc();
    }

    @GetMapping("/date/{date}")
    public List<Appointment> getAppointmentsByDate(@PathVariable String date) {
        return appointmentRepository
                .findByAppointmentDateOrderByAppointmentTimeAsc(LocalDate.parse(date));
    }

    @GetMapping("/patient/{patientId}")
    public List<Appointment> getAppointmentsByPatient(@PathVariable Long patientId) {
        return appointmentRepository
                .findByPatientIdOrderByAppointmentDateDescAppointmentTimeAsc(patientId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAppointment(
            @PathVariable Long id,
            @RequestBody Appointment updatedAppointment) {

        Optional<Appointment> existing = appointmentRepository.findById(id);

        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Appointment appointment = existing.get();

        if (updatedAppointment.getPatientId() != null) {
            appointment.setPatientId(updatedAppointment.getPatientId());
        }
        if (updatedAppointment.getPatientName() != null) {
            appointment.setPatientName(updatedAppointment.getPatientName());
        }
        if (updatedAppointment.getAppointmentDate() != null) {
            appointment.setAppointmentDate(updatedAppointment.getAppointmentDate());
        }
        if (updatedAppointment.getAppointmentTime() != null) {
            appointment.setAppointmentTime(updatedAppointment.getAppointmentTime());
        }
        if (updatedAppointment.getConsultationType() != null) {
            appointment.setConsultationType(updatedAppointment.getConsultationType());
        }
        if (updatedAppointment.getConsultationMode() != null) {
            appointment.setConsultationMode(updatedAppointment.getConsultationMode());
        }
        if (updatedAppointment.getStatus() != null) {
            appointment.setStatus(updatedAppointment.getStatus());
        }
        if (updatedAppointment.getReason() != null) {
            appointment.setReason(updatedAppointment.getReason());
        }

        return ResponseEntity.ok(appointmentRepository.save(appointment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        if (!appointmentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        appointmentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
