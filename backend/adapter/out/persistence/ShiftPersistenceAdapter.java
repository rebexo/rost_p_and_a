package org.roster.backend.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.roster.backend.application.port.out.ShiftPort;
import org.roster.backend.domain.Shift;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Dieser Adapter implementiert den "Output Port" der Applikation.
 * Er übersetzt die abstrakten Datenbank-Wünsche der Applikation (z.B. "saveShift")
 * in konkrete Aufrufe an die Spring Data JPA Repositories.
 */
@Component // Macht die Klasse als Spring Bean verfügbar, damit sie in den Service injiziert werden kann
@RequiredArgsConstructor // Lombok generiert den Konstruktor für die final Felder
public class ShiftPersistenceAdapter implements ShiftPort {

    // Hier nutzen wir die bestehenden JPA-Repositories als "Werkzeuge"
    private final ShiftRepository shiftRepository;
    private final TemplateShiftRepository templateShiftRepository;

    @Override
    public Shift saveShift(Shift shift) {
        // Leitet direkt an JPA weiter
        return shiftRepository.save(shift);
    }

    @Override
    public List<Shift> findAllShifts() {
        return shiftRepository.findAll();
    }

    @Override
    public Optional<Shift> findShiftById(UUID id) {
        return shiftRepository.findById(id);
    }

    @Override
    public void deleteShift(Shift shift) {
        shiftRepository.delete(shift);
    }

    @Override
    public boolean isShiftUsedInTemplate(UUID shiftId) {
        // Hier kapseln wir die Logik, die vorher im Service "versteckt" war.
        // Der Service fragt nun fachlich: "Wird die Schicht benutzt?",
        // und der Adapter weiß technisch: "Das prüfe ich in der template_shifts Tabelle."
        return templateShiftRepository.existsByShiftId(shiftId);
    }
}