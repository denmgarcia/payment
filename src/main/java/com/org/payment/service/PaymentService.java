package com.org.payment.service;


import com.org.payment.PaymentRequest;
import com.org.payment.entity.Payment;
import com.org.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    PaymentRepository paymentRepository;


    public Payment postPaymentService(PaymentRequest paymentRequest){
        Payment payment = new Payment();
        payment.setCustomer(paymentRequest.getCustomer());
        payment.setPrice(paymentRequest.getPrice());
        payment.setProduct(paymentRequest.getProduct());
        paymentRepository.save(payment);
        return payment;
    }
}
