package com.routemin.RouteMinBackend.service;


import com.routemin.RouteMinBackend.entity.Payment;

public interface PaymentInvoiceService {

   
//    void generateInvoice(Payment payment);
    void generateInvoice(Long paymentId);
}