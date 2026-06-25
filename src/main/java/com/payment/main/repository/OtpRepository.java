package com.payment.main.repository;

import com.payment.main.entity.OtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OtpRepository extends JpaRepository<OtpEntity, Long> {

    Optional<OtpEntity> findTopByMobileNumberOrderByCreatedAtDesc(String mobileNumber);
}