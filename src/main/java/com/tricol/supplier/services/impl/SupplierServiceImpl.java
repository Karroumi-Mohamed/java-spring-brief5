package com.tricol.supplier.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tricol.supplier.entities.Supplier;
import com.tricol.supplier.repositories.SupplierRepository;
import com.tricol.supplier.services.SupplierService;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    public Supplier addSupplier(Supplier supplier) {
        if (supplier.getCompany() == null || supplier.getCompany().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        if (supplier.getEmail() == null || supplier.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        return supplierRepository.save(supplier);
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    @Override
    public Optional<Supplier> getSupplierById(Long id) {
        return supplierRepository.findById(id);
    }

    @Override
    public Supplier updateSupplier(Long id, Supplier supplier) {
        Optional<Supplier> existingSupplier = supplierRepository.findById(id);

        if (existingSupplier.isEmpty()) {
            throw new IllegalArgumentException("Supplier with ID " + id + " not found");
        }

        Supplier supplierToUpdate = existingSupplier.get();

        if (supplier.getCompany() != null) {
            supplierToUpdate.setCompany(supplier.getCompany());
        }
        if (supplier.getAddress() != null) {
            supplierToUpdate.setAddress(supplier.getAddress());
        }
        if (supplier.getContactPerson() != null) {
            supplierToUpdate.setContactPerson(supplier.getContactPerson());
        }
        if (supplier.getEmail() != null) {
            supplierToUpdate.setEmail(supplier.getEmail());
        }
        if (supplier.getPhone() != null) {
            supplierToUpdate.setPhone(supplier.getPhone());
        }
        if (supplier.getCity() != null) {
            supplierToUpdate.setCity(supplier.getCity());
        }
        if (supplier.getIce() != null) {
            supplierToUpdate.setIce(supplier.getIce());
        }

        return supplierRepository.save(supplierToUpdate);
    }

    @Override
    public void deleteSupplier(Long id) {
        if (!supplierRepository.existsById(id)) {
            throw new IllegalArgumentException("Supplier with ID " + id + " not found");
        }
        supplierRepository.deleteById(id);
    }

    @Override
    public List<Supplier> findByCompany(String company) {
        return supplierRepository.findByCompanyContainingIgnoreCase(company);
    }

    @Override
    public List<Supplier> findByCity(String city) {
        return supplierRepository.findByCity(city);
    }

    @Override
    public Optional<Supplier> findByEmail(String email) {
        return supplierRepository.findByEmail(email);
    }

    @Override
    public Optional<Supplier> findByIce(String ice) {
        return supplierRepository.findByIce(ice);
    }
}