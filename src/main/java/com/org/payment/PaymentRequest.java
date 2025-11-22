package com.org.payment;


import lombok.*;

@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {

    public String product;

    public Long price;

    public String customer;

}
