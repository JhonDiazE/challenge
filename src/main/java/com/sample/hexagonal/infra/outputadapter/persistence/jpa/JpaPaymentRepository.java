package com.sample.hexagonal.infra.outputadapter.persistence.jpa;

import com.sample.hexagonal.infra.outputadapter.persistence.jpa.entity.PaymentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaPaymentRepository extends JpaRepository<PaymentEntity, Long> {
    Page<PaymentEntity> findByProvider(String provider, Pageable pageable);
}
