package com.apexcare.billing;
import jakarta.persistence.*;
@Entity
public class Bill {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long patientId; private Long appointmentId; private double consultationFee; private double medicineFee; private double total; private String status;
 public Long getId(){return id;} public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
 public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;}
 public double getConsultationFee(){return consultationFee;} public void setConsultationFee(double v){consultationFee=v;}
 public double getMedicineFee(){return medicineFee;} public void setMedicineFee(double v){medicineFee=v;}
 public double getTotal(){return total;} public void setTotal(double v){total=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
