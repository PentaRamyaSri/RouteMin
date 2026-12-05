package com.routemin.RouteMinBackend.util;

import java.util.Set;

import org.springframework.stereotype.Component;

import com.routemin.RouteMinBackend.repository.RegisterRepository;

/**
 * Temporary User Validator.
 *
 * Since Registration and Authentication
 * modules are not yet developed,
 * we validate user IDs using hardcoded values.
 *
 * Later this class will be replaced
 * with JWT Authentication.
 */
@Component
public class UserValidator {

	private final RegisterRepository registerRepository;

	public UserValidator(RegisterRepository registerRepository) {
	    this.registerRepository = registerRepository;
	}
	
//    private static final Set<Long> VALID_USERS =
//            Set.of(1L);

    /**
     * Validate whether user exists.
     *
     * @param userId Logged-in user ID
     * @return true if valid
     */
    public boolean isValidUser(Long userId) {

    	return registerRepository.existsById(userId);

    }

}