package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;

import com.example.demo.entities.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
@TestInstance(Lifecycle.PER_CLASS)
class EntityUnitTest {

  @Autowired
  private TestEntityManager entityManager;

  private Doctor d1;

  private Patient p1;

  private Room r1;

  private Appointment a1;
  private Appointment a2;
  private Appointment a3;

  /**
   * TODO
   * Implement tests for each Entity class: Doctor, Patient, Room and Appointment.
   * Make sure you are as exhaustive as possible. Coverage is checked ;)
   */
  @Nested
  class DoctorTest {
    @Test
    void shouldCreateDoctorWithConstructor() {
      d1 = new Doctor("Juan", "Carlos", 34, "j.carlos@hospital.accwe");

      assertThat(d1.getFirstName()).isEqualTo("Juan");
      assertThat(d1.getLastName()).isEqualTo("Carlos");
      assertThat(d1.getAge()).isEqualByComparingTo(34);
      assertThat(d1.getEmail()).isEqualTo("j.carlos@hospital.accwe");
    }

    @Test
    void shouldCreateDoctorWithEmptyConstructor() {
      d1 = new Doctor();

      assertTrue(d1 != null);
    }

    @Test
    void shouldSetDoctorFields() {
      d1 = new Doctor();
      d1.setFirstName("Juan");
      d1.setLastName("Carlos");
      d1.setAge(34);
      d1.setEmail("j.carlos@hospital.accwe");

      assertThat(d1.getFirstName()).isEqualTo("Juan");
      assertThat(d1.getLastName()).isEqualTo("Carlos");
      assertThat(d1.getAge()).isEqualByComparingTo(34);
      assertThat(d1.getEmail()).isEqualTo("j.carlos@hospital.accwe");
    }

    @Test
    void shouldPersisDoctor() {
      long countBefore = (long) entityManager.getEntityManager()
          .createQuery("SELECT COUNT(d) FROM Doctor d")
          .getSingleResult();

      d1 = new Doctor("Juan carlos", "ramirez", 34, "j.carlos@hospital.accwe");

      Doctor saved = entityManager.persistAndFlush(d1);
      long countAfter = (long) entityManager.getEntityManager()
          .createQuery("SELECT COUNT(d) FROM Doctor d")
          .getSingleResult();

      assertThat(saved.getId()).isGreaterThan(0);
      assertThat(countAfter).isEqualTo(countBefore + 1);
      assertThat(saved.getFirstName()).isEqualTo("Juan carlos");
      assertThat(saved.getLastName()).isEqualTo("ramirez");
      assertThat(saved.getAge()).isEqualByComparingTo(34);
      assertThat(saved.getEmail()).isEqualTo("j.carlos@hospital.accwe");
    }

    @Test
    void ShouldSetAndGetDoctorId() {
      d1 = new Doctor();
      d1.setId(6L);

      assertThat(d1.getId()).isEqualTo(6);
    }
  }

  @Nested
  class PatientTests {
    @Test
    void shouldCreatePatientWithConstructor() {
      p1 = new Patient("Juan", "Carlos", 34, "j.carlos@hospital.accwe");

      assertThat(p1.getFirstName()).isEqualTo("Juan");
      assertThat(p1.getLastName()).isEqualTo("Carlos");
      assertThat(p1.getAge()).isEqualByComparingTo(34);
      assertThat(p1.getEmail()).isEqualTo("j.carlos@hospital.accwe");
    }

    @Test
    void shouldCreatePatientWithEmptyConstructor() {
      p1 = new Patient();

      assertTrue(p1 != null);
    }

    @Test
    void shouldSetPatientFields() {
      p1 = new Patient();
      p1.setFirstName("Juan");
      p1.setLastName("Carlos");
      p1.setAge(34);
      p1.setEmail("j.carlos@hospital.accwe");

      assertThat(p1.getFirstName()).isEqualTo("Juan");
      assertThat(p1.getLastName()).isEqualTo("Carlos");
      assertThat(p1.getAge()).isEqualByComparingTo(34);
      assertThat(p1.getEmail()).isEqualTo("j.carlos@hospital.accwe");
    }

    @Test
    void shouldPersisPatient() {
      long countBefore = (long) entityManager.getEntityManager()
          .createQuery("SELECT COUNT(p) FROM Patient p")
          .getSingleResult();

      p1 = new Patient("Juan ignacio", "ramirez", 34, "j.carlos@hospital.accwe");

      Patient saved = entityManager.persistAndFlush(p1);
      long countAfter = (long) entityManager.getEntityManager()
          .createQuery("SELECT COUNT(p) FROM Patient p")
          .getSingleResult();

      assertThat(saved.getId()).isGreaterThan(0);
      assertThat(countAfter).isEqualTo(countBefore + 1);
      assertThat(saved.getFirstName()).isEqualTo("Juan ignacio");
      assertThat(saved.getLastName()).isEqualTo("ramirez");
      assertThat(saved.getAge()).isEqualByComparingTo(34);
      assertThat(saved.getEmail()).isEqualTo("j.carlos@hospital.accwe");
    }

    @Test
    void ShouldSetAndGetPatientId() {
      p1 = new Patient();
      p1.setId(6L);

      assertThat(p1.getId()).isEqualTo(6);
    }
  }

  @Nested
  public class RoomTest {

    @Test
    void shouldCreateRoomEmptyConstructor() {
      r1 = new Room();
      assertThat(r1).isNotNull();
    }

    @Test
    void shouldCreateRoomWithConstructor() {
      r1 = new Room("Dermatology");

      assertThat(r1.getRoomName()).isEqualTo("Dermatology");
    }

    @Test
    void shouldPersisRoom() {
      long countBefore = (long) entityManager.getEntityManager()
          .createQuery("SELECT COUNT(r) FROM Room r")
          .getSingleResult();

      r1 = new Room("Dermatology");

      Room saved = entityManager.persistAndFlush(r1);
      long countAfter = (long) entityManager.getEntityManager()
          .createQuery("SELECT COUNT(r) FROM Room r")
          .getSingleResult();

      assertThat(countAfter).isEqualTo(countBefore + 1);
      assertThat(saved.getRoomName()).isEqualTo("Dermatology");
    }

  }

  @Nested
  class AppointmentTest {

    @Test
    void shouldCreateAppointmentWithConstructor() {
      Patient patient = new Patient("Jose Luis", "Olaya", 37, "j.olaya@email.com");
      Doctor doctor = new Doctor("Perla", "Amalia", 24, "p.amalia@hospital.accwe");
      Room room = new Room("Dermatology");

      LocalDateTime startsAt = LocalDateTime.now();
      LocalDateTime finishesAt = LocalDateTime.now().plusHours(1);

      a1 = new Appointment(patient, doctor, room, startsAt, finishesAt);

      assertThat(a1.getPatient()).isEqualTo(patient);
      assertThat(a1.getDoctor()).isEqualTo(doctor);
      assertThat(a1.getRoom()).isEqualTo(room);
      assertThat(a1.getStartsAt()).isEqualTo(startsAt);
      assertThat(a1.getFinishesAt()).isEqualTo(finishesAt);

    }

    @Test
    void shoulAppointmentsOverlapWhenSameStartTime() {

      Patient patient1 = new Patient("Jose Luis", "Olaya", 37, "j.olaya@email.com");
      Patient patient2 = new Patient("Mariela", "Eric", 42, "m.eric@email.com");

      Doctor doctor1 = new Doctor("Carina", "Zaray", 49, "c.zaray@hospital.accwe");
      Doctor doctor2 = new Doctor("Reyna", "Cayetana", 28, "r.cayetana@hospital.accwe");

      Room room1 = new Room("Dermatology");

      LocalDateTime startsAt = LocalDateTime.now();
      LocalDateTime finishesAt = LocalDateTime.now().plusHours(1);
      LocalDateTime startsAt2 = LocalDateTime.now();
      LocalDateTime finishesAt2 = LocalDateTime.now().plusHours(2);

      a1 = new Appointment(patient1, doctor1, room1, startsAt, finishesAt);
      a2 = new Appointment(patient2, doctor2, room1, startsAt2, finishesAt2);

      assertThat(a1.overlaps(a2)).isTrue();

    }

    @Test
    void shoulAppointmentsOverlapWhenSameFinishTime() {

      Patient patient1 = new Patient("Jose Luis", "Olaya", 37, "j.olaya@email.com");
      Patient patient2 = new Patient("Mariela", "Eric", 42, "m.eric@email.com");

      Doctor doctor1 = new Doctor("Carina", "Zaray", 49, "c.zaray@hospital.accwe");
      Doctor doctor2 = new Doctor("Reyna", "Cayetana", 28, "r.cayetana@hospital.accwe");

      Room room1 = new Room("Dermatology");

      LocalDateTime startsAt = LocalDateTime.now();
      LocalDateTime startsAt2 = LocalDateTime.now().plusMinutes(20);
      LocalDateTime finishesAt = LocalDateTime.now().plusHours(1);

      a1 = new Appointment(patient1, doctor1, room1, startsAt, finishesAt);
      a2 = new Appointment(patient2, doctor2, room1, startsAt2, finishesAt);

      assertThat(a1.overlaps(a2)).isTrue();

    }

    @Test
    void shoulAppointmentsOverlapWhenBFinishInsideA() {

      Patient patient1 = new Patient("Jose Luis", "Olaya", 37, "j.olaya@email.com");
      Patient patient2 = new Patient("Mariela", "Eric", 42, "m.eric@email.com");

      Doctor doctor1 = new Doctor("Carina", "Zaray", 49, "c.zaray@hospital.accwe");
      Doctor doctor2 = new Doctor("Reyna", "Cayetana", 28, "r.cayetana@hospital.accwe");

      Room room1 = new Room("Dermatology");

      LocalDateTime startsAtA = LocalDateTime.now();
      LocalDateTime startsAtB = LocalDateTime.now().plusMinutes(10);
      LocalDateTime finishesAtA = LocalDateTime.now().plusHours(1).plusMinutes(20);
      LocalDateTime finishesAtB = LocalDateTime.now().plusHours(1);

      a1 = new Appointment(patient1, doctor1, room1, startsAtA, finishesAtA);
      a2 = new Appointment(patient2, doctor2, room1, startsAtB, finishesAtB);

      assertThat(a1.overlaps(a2)).isTrue();

    }

    @Test
    void shoulAppointmentsOverlapWhenAFinishInsideB() {

      Patient patient1 = new Patient("Jose Luis", "Olaya", 37, "j.olaya@email.com");
      Patient patient2 = new Patient("Mariela", "Eric", 42, "m.eric@email.com");

      Doctor doctor1 = new Doctor("Carina", "Zaray", 49, "c.zaray@hospital.accwe");
      Doctor doctor2 = new Doctor("Reyna", "Cayetana", 28, "r.cayetana@hospital.accwe");

      Room room1 = new Room("Dermatology");

      LocalDateTime startsAtA = LocalDateTime.now();
      LocalDateTime startsAtB = LocalDateTime.now().plusMinutes(10);
      LocalDateTime finishesAtA = LocalDateTime.now().plusHours(1).plusMinutes(1);
      LocalDateTime finishesAtB = LocalDateTime.now().plusHours(1);

      a1 = new Appointment(patient1, doctor1, room1, startsAtA, finishesAtA);
      a2 = new Appointment(patient2, doctor2, room1, startsAtB, finishesAtB);

      assertThat(a1.overlaps(a2)).isTrue();

    }

  }

}
