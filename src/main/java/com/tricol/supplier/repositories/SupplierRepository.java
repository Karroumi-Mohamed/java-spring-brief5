package com.tricol.supplier.repositories;

import com.tricol.supplier.entities.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    List<Supplier> findByCompany(String company);

    List<Supplier> findByCompanyContainingIgnoreCase(String company);

    List<Supplier> findByCity(String city);

    Optional<Supplier> findByEmail(String email);
    List<Supplier> findByEmailEndingWith(String emailDomain);

    Optional<Supplier> findByIce(String ice);

    List<Supplier> findByPhone(String phone);

    long countByCity(String city);
}