package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/AppointmentRepository.java
// ================================================================
import com.petcare.petcare_backend.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Gets all appointments for one user
    // SQL: SELECT * FROM appointments WHERE user_id = ?
    List<Appointment> findByUserId(Long userId);

    // Gets all appointments for one pet
    // SQL: SELECT * FROM appointments WHERE pet_id = ?
    List<Appointment> findByPetId(Long petId);
}
