package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.repository.PaymentRepository;

@Service
public class PaymentService 
{
    @Autowired
    private PaymentRepository repo;

    // Add Payment
    public Payment addPayment(Payment p)
    {
        return repo.save(p);
    }

    // Get all payments
    public List<Payment> getAllPayments()
    {
        return repo.findAll();
    }
}