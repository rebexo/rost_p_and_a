package org.roster.backend.application.port.out;

import org.roster.backend.domain.Shift;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ShiftPort {

    /**
     * Speichert eine Schicht (Create oder Update).
     */
    Shift saveShift(Shift shift);

    /**
     * Findet alle Schichten im System.
     */
    List<Shift> findAllShifts();

    /**
     * Findet eine Schicht anhand ihrer ID.
     */
    Optional<Shift> findShiftById(UUID id);

    /**
     * Löscht eine Schicht.
     */
    void deleteShift(Shift shift);

    /**
     * Prüft fachlich, ob eine Schicht in irgendeinem Template verwendet wird.
     * Dies abstrahiert die technische Abfrage (existsByShiftId) auf ein fachliches Level.
     */
    boolean isShiftUsedInTemplate(UUID shiftId);
}