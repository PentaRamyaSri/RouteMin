package com.routemin.RouteMinBackend.service;

import com.routemin.RouteMinBackend.dto.UserInfoResponseDto;
import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.entity.Subscription;

public interface SubscriptionService {

    
//     * Returns the current user's active subscription.
 
    Subscription getCurrentSubscription();

   
//     * Creates FREE subscription during registration.
     
    Subscription createFreeSubscription(Register user);


//     Returns the active subscription for the given user.
//     Used during login because the Register user is already known.

    Subscription getSubscriptionByUser(Register user);


  
//      Activates PREMIUM after successful payment verification.
   
    Subscription activatePremium(Register user);
    
    
    UserInfoResponseDto getCurrentUserInfo(Long userId);
    
    
    
    
}
