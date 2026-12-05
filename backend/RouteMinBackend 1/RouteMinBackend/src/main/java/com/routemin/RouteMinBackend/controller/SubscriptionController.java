package com.routemin.RouteMinBackend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.routemin.RouteMinBackend.dto.UserInfoResponseDto;

import com.routemin.RouteMinBackend.service.SubscriptionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

	private final SubscriptionService subscriptionService;

	@GetMapping("/userme/{userId}")
	public UserInfoResponseDto getUserInfo(@PathVariable Long userId) {

		return subscriptionService.getCurrentUserInfo(userId);
	}
}
