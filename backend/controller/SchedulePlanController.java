//package org.roster.backend.controller;
//
//import org.roster.backend.domain.SchedulePlan;
//import org.roster.backend.repository.SchedulePlanRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/plans") // Alle Anfragen an /api/plans landen hier
//public class SchedulePlanController {
//
//    @Autowired // Spring kümmert sich um die Initialisierung des Repositories
//    private SchedulePlanRepository schedulePlanRepository;
//
//    // Endpunkt zum Abrufen aller Pläne
//    @GetMapping
//    public List<SchedulePlan> getAllPlans() {
//        return schedulePlanRepository.findAll();
//    }
//
//    // Endpunkt zum Erstellen eines neuen Plans
//    @PostMapping
//    public SchedulePlan createPlan(@RequestBody SchedulePlan newPlan) {
//        return schedulePlanRepository.save(newPlan);
//    }
//}
//
//
