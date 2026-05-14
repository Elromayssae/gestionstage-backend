package com.example.gestionstage.controller;

import com.example.gestionstage.entity.Service;
import com.example.gestionstage.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin("*")
public class ServiceController {

    @Autowired
    private ServiceRepository serviceRepository;

    @PostMapping
    public Service ajouterService(@RequestBody Service service) {
        return serviceRepository.save(service);
    }

    @GetMapping
    public List<Service> afficherServices() {
        return serviceRepository.findAll();
    }

    @GetMapping("/{id}")
    public Service getServiceById(@PathVariable Long id) {
        return serviceRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Service modifierService(@PathVariable Long id, @RequestBody Service nouveauService) {
        Service service = serviceRepository.findById(id).orElse(null);

        if (service != null) {
            service.setNomService(nouveauService.getNomService());
            service.setDescription(nouveauService.getDescription());
            service.setCapacite(nouveauService.getCapacite());
            service.setResponsable(nouveauService.getResponsable());
            service.setStatut(nouveauService.getStatut());

            return serviceRepository.save(service);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String supprimerService(@PathVariable Long id) {
        serviceRepository.deleteById(id);
        return "Service supprimé avec succès";
    }
}