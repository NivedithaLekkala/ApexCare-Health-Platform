package com.apexcare.appointment;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentRepository repository;
    private final PatientClient patientClient;
    private final BillingClient billingClient;

    public AppointmentController(
            AppointmentRepository repository,
            PatientClient patientClient,
            BillingClient billingClient) {

        this.repository = repository;
        this.patientClient = patientClient;
        this.billingClient = billingClient;
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAppointment(@PathVariable Long id) {

        return repository.findById(id)
                .map(appointment -> {

                    Map<String, Object> response = new HashMap<>();
                    response.put("appointment", appointment);

                    try {
                        Map<String, Object> patient =
                                patientClient.getPatient(appointment.getPatientId());

                        response.put("patient", patient);

                    } catch (Exception e) {
                        response.put("patient", "Patient Service unavailable");
                    }

                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createAppointment(
            @RequestBody Appointment appointment) {

        Appointment saved = repository.save(appointment);

        Map<String, Object> bill = new HashMap<>();
        bill.put("patientId", saved.getPatientId());
        bill.put("appointmentId", saved.getId());
        bill.put("consultationFee", 500);
        bill.put("medicineFee", 0);
        bill.put("status", "PENDING");

        try {
            Map<String, Object> billingResponse =
                    billingClient.create(bill);

            Map<String, Object> response = new HashMap<>();
            response.put("appointment", saved);
            response.put("bill", billingResponse);

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            Map<String, Object> response = new HashMap<>();
            response.put("appointment", saved);
            response.put("bill", "Billing Service unavailable");

            return ResponseEntity.ok(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(
            @PathVariable Long id,
            @RequestBody Appointment appointment) {

        return repository.findById(id)
                .map(existing -> {

                    existing.setPatientId(appointment.getPatientId());
                    existing.setDoctorName(appointment.getDoctorName());
                    existing.setAppointmentTime(
                            appointment.getAppointmentTime());
                    existing.setStatus(appointment.getStatus());

                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(
            @PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}