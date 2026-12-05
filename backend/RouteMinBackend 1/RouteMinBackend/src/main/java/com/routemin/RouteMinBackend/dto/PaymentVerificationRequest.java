package com.routemin.RouteMinBackend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PaymentVerificationRequest {

    
//       Razorpay order created by our backend.
     
    @NotBlank(message = "Razorpay order ID is required")
    private String razorpayOrderId;


//  Razorpay payment ID returned after successful payment.
   
    @NotBlank(message = "Razorpay payment ID is required")
    private String razorpayPaymentId;

  
//      Razorpay signature returned by the frontend.
     

    @NotBlank(message = "Razorpay signature is required")
    private String razorpaySignature;
}