package com.org.payment.controller;


import com.org.payment.PaymentRequest;
import com.org.payment.dto.PaymentDTO;
import com.org.payment.entity.Payment;
import com.org.payment.response.APIResponse;
import com.org.payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/")
public class PaymentController {

    @Autowired
    PaymentService paymentService;

    @PostMapping("/payment")
    public ResponseEntity<?> postPayment(@RequestBody PaymentRequest paymentRequest){
        Payment payResponse = paymentService.postPaymentService(paymentRequest);

        APIResponse apiResponse = new APIResponse<>(
                "Successfully saved product", 200, payResponse);

        return ResponseEntity.ok(apiResponse);
    }
    @GetMapping("/payment")
    public ResponseEntity<?> getPayment(@PathVariable String paymentType){


        return ResponseEntity.ok("");
    }
}
