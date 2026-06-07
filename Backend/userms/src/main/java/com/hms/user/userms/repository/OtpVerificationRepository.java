package com.hms.user.userms.repository;

import com.hms.user.userms.entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OtpVerificationRepository extends JpaRepository<OtpVerification, Long> {
    Optional<OtpVerification> findByEmail(String email);
    Optional<OtpVerification> findByOtpCode(String otpCode);
    void deleteByEmail(String email);
}
