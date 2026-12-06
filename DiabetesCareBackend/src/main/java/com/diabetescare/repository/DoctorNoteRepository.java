
package com.diabetescare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.diabetescare.entity.DoctorNote;

public interface DoctorNoteRepository extends JpaRepository<DoctorNote, Long> {

    List<DoctorNote> findByPatientIdOrderByNoteDateDesc(Long patientId);

    List<DoctorNote> findAllByOrderByNoteDateDesc();
}
