package org.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.dto.CoffeeUsageAdminDTO;
import org.dto.CoffeeUsageClientDTO;
import org.entity.CoffeeUsage;
import org.mapp.CoffeeUsageMapper;
import org.repository.CoffeeUsageRepository;

import java.util.List;

@ApplicationScoped
public class CoffeeUsageService {

    @Inject
    CoffeeUsageRepository repository;

    public List<CoffeeUsageClientDTO> getAllClient() {
        return repository.find("available", true)
                .stream()
                .map(CoffeeUsageMapper::toClientDTO)
                .toList();
    }

    public List<CoffeeUsageAdminDTO> getAllAdmin() {
        return repository.listAll()
                .stream()
                .map(CoffeeUsageMapper::toAdminDTO)
                .toList();
    }

    public List<CoffeeUsage> listAll() {
        return repository.listAll();
    }

    public List<CoffeeUsage> listAvailable() {
        return repository.find("available", true).list();
    }

    public CoffeeUsage findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public long add(CoffeeUsage usage) {
        repository.persist(usage);
        return usage.getId();
    }

    @Transactional
    public boolean update(Long id, CoffeeUsage updatedUsage) {
        CoffeeUsage existingUsage = repository.findById(id);
        if (existingUsage == null) {
            return false;
        }
        existingUsage.setMachine(updatedUsage.getMachine());
        existingUsage.setDescription(updatedUsage.getDescription());
        existingUsage.setProduces(updatedUsage.getProduces());
        existingUsage.setCost(updatedUsage.getCost());
        existingUsage.setQuantity(updatedUsage.getQuantity());
        return true;
    }

    @Transactional
    public void update(CoffeeUsage usage) {
        repository.persist(usage);
    }

    @Transactional
    public boolean deleteById(Long id) {
        return repository.deleteById(id);
    }
}