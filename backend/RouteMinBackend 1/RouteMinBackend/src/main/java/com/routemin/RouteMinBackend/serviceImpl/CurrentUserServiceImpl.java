package com.routemin.RouteMinBackend.serviceImpl;

import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.exception.ResourceNotFoundException;
import com.routemin.RouteMinBackend.repository.RegisterRepository;
import com.routemin.RouteMinBackend.service.CurrentUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrentUserServiceImpl implements CurrentUserService {

    private final RegisterRepository registerRepository;

    @Override
    public Register getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return registerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Authenticated user not found."));
    }
}
