package com.tricol.supplier.services;

import java.util.List;
import java.util.Optional;

import com.tricol.supplier.entities.Supplier;


public interface SupplierService {

    Supplier addSupplier(Supplier supplier);

    List<Supplier> getAllSuppliers();

    Optional<Supplier> getSupplierById(Long id);

    Supplier updateSupplier(Long id, Supplier supplier);

    void deleteSupplier(Long id);

    List<Supplier> findByCompany(String company);

    List<Supplier> findByCity(String city);

    Optional<Supplier> findByEmail(String email);

    Optional<Supplier> findByIce(String ice);
}