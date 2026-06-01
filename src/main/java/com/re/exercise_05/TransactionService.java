package com.re.exercise_05;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    public void processTransaction(double amount, String address) {
        // Chỉ còn duy nhất logic cốt lõi
        System.out.println("Đang lưu giao dịch vào DB...");
    }
}