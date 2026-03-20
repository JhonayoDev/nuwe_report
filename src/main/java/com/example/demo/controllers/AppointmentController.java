package com.example.demo.controllers;

import com.example.demo.repositories.*;
import com.example.demo.entities.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AppointmentController {

  @Autowired
  AppointmentRepository appointmentRepository;

  @GetMapping("/appointments")
  public ResponseEntity<List<Appointment>> getAllAppointments() {
    List<Appointment> appointments = new ArrayList<>();

    appointmentRepository.findAll().forEach(appointments::add);

    if (appointments.isEmpty()) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    return new ResponseEntity<>(appointments, HttpStatus.OK);
  }

  @GetMapping("/appointments/{id}")
  public ResponseEntity<Appointment> getAppointmentById(@PathVariable("id") long id) {
    Optional<Appointment> appointment = appointmentRepository.findById(id);

    if (appointment.isPresent()) {
      return new ResponseEntity<>(appointment.get(), HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @PostMapping("/appointment")
  public ResponseEntity<List<Appointment>> createAppointment(@RequestBody Appointment appointment) {
    /**
     * TODO
     * Implement this function, which acts as the POST /api/appointment endpoint.
     * Make sure to check out the whole project. Specially the Appointment.java
     * class
     */
    if (!appointment.getFinishesAt().isBefore(appointment.getStartsAt())) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    List<Appointment> allAppointmemts = appointmentRepository.findAll();
    boolean hasConflict = allAppointmemts.stream()
        .anyMatch(exist -> exist.overlaps(appointment)
            || (exist.getDoctor().getId() == appointment.getDoctor().getId() && timesOverlap(exist, appointment))
            || (exist.getPatient().getId() == appointment.getPatient().getId() && timesOverlap(exist, appointment)));

    if (hasConflict) {
      return new ResponseEntity<>(HttpStatus.NOT_ACCEPTABLE);
    }
    appointmentRepository.save(appointment);
    return new ResponseEntity<>(HttpStatus.OK);
  }

  @DeleteMapping("/appointments/{id}")
  public ResponseEntity<HttpStatus> deleteAppointment(@PathVariable("id") long id) {

    Optional<Appointment> appointment = appointmentRepository.findById(id);

    if (!appointment.isPresent()) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    appointmentRepository.deleteById(id);

    return new ResponseEntity<>(HttpStatus.OK);

  }

  @DeleteMapping("/appointments")
  public ResponseEntity<HttpStatus> deleteAllAppointments() {
    appointmentRepository.deleteAll();
    return new ResponseEntity<>(HttpStatus.OK);
  }

  private boolean timesOverlap(Appointment a, Appointment b) {
    return a.getStartsAt().equals(b.getStartsAt())
        || a.getFinishesAt().equals(b.getFinishesAt())
        || (b.getFinishesAt().isAfter(a.getStartsAt()) && b.getFinishesAt().isBefore(a.getFinishesAt()))
        || (b.getStartsAt().isAfter(a.getStartsAt()) && b.getStartsAt().isBefore(a.getFinishesAt()));
  }

}
