package com.org.payment.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentDTO {

    private String product;
    private Long price;
    private String customer;
}
