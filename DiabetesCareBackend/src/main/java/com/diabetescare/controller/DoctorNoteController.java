
package com.diabetescare.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.DoctorNote;
import com.diabetescare.repository.DoctorNoteRepository;

@RestController
@RequestMapping("/api/doctor-notes")
@CrossOrigin(origins = "*")
public class DoctorNoteController {

    private final DoctorNoteRepository noteRepository;

    public DoctorNoteController(DoctorNoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @PostMapping
    public ResponseEntity<?> saveNote(@RequestBody DoctorNote note) {
        if (note.getPatientId() == null ||
            note.getPatientId() <= 0 ||
            note.getNoteDate() == null ||
            note.getObservations() == null ||
            note.getObservations().isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Patient, note date, and observations are required.");
        }

        DoctorNote savedNote = noteRepository.save(note);
        return ResponseEntity.ok(savedNote);
    }

    @GetMapping
    public ResponseEntity<List<DoctorNote>> getAllNotes() {
        return ResponseEntity.ok(
                noteRepository.findAllByOrderByNoteDateDesc());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<DoctorNote>> getNotesByPatient(
            @PathVariable Long patientId) {
        return ResponseEntity.ok(
                noteRepository.findByPatientIdOrderByNoteDateDesc(patientId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateNote(
            @PathVariable Long id,
            @RequestBody DoctorNote updatedNote) {

        Optional<DoctorNote> existing = noteRepository.findById(id);

        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        DoctorNote note = existing.get();
        note.setPatientId(updatedNote.getPatientId());
        note.setPatientName(updatedNote.getPatientName());
        note.setNoteDate(updatedNote.getNoteDate());
        note.setConsultationType(updatedNote.getConsultationType());
        note.setObservations(updatedNote.getObservations());
        note.setRecommendations(updatedNote.getRecommendations());
        note.setFollowup(updatedNote.getFollowup());
        note.setNextVisit(updatedNote.getNextVisit());

        return ResponseEntity.ok(noteRepository.save(note));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        if (!noteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        noteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

