package com.re.exercise_05;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionAspect {

    @Before("execution(* com.re.exercise_05*(..)) && args(amount, address)")
    public void validateTransaction(double amount, String address) {
        // Kiểm tra tiền âm
        if (amount < 0) throw new IllegalArgumentException("Số tiền không được âm");
        // Kiểm tra ví
        if (address == null || address.length() < 5) throw new InvalidAddressException("Địa chỉ ví không hợp lệ");
        // Kiểm tra giao dịch lớn
        if (amount > 10000) throw new HighRiskException("Giao dịch > 10,000 USD cần duyệt thủ công");
    }
}
