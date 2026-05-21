package org.example.java_web_service_session07_bai2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP";

    @Before("execution(* org.example.java_web_service_session07_bai2.service.ProducService.add*(..))")

    public void verifyUser(JoinPoint joinPoint) {

        if (!"ADMIN".equals(currentUserRole)) {

            System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");

            throw new RuntimeException("Chỉ ADMIN mới được phép thêm dữ liệu");

        }
    }
}

