package com.webrtc.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.webrtc.exception.BadUserRequest;
import com.webrtc.exception.UniqueIdentityException;
import com.webrtc.model.User;
import com.webrtc.model.dto.LoginRequest;
import com.webrtc.model.dto.UserDto;
import com.webrtc.security.JwtTokenUtil;
import com.webrtc.security.JwtUser;
import com.webrtc.service.IUserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.log4j.Log4j2;

@RestController
@RequestMapping("/auth")
@Log4j2
public class AuthController {
	
	@Autowired
	IUserService userService;
	
	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@Autowired
	UserDetailsService userDetailsService;
	
	@Autowired
	ObjectMapper mapper;

	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest
			, BindingResult result,HttpServletRequest request) {
		
		Map<String, Object> response = new HashMap<>();
		Map<String, Object> data = new HashMap<>();
		log.info("Login Api Called");
		if (loginRequest == null) {
			throw new BadUserRequest("Invalid Request");
		} else if (result.hasFieldErrors()) {
			throw new BadUserRequest(result.getFieldError().getDefaultMessage());
		} else {
			User existingUser = userService.findUserByEmailId(loginRequest.getEmail());
			if (existingUser == null) {
				throw new UniqueIdentityException("This Email Id not registered with us.");
			} else if (!(User.PASSWORD_ENCODER.matches(loginRequest.getPassword(), existingUser.getPassword()))) {
				throw new BadUserRequest("Wrong Password");
			}else {
				final JwtUser userDetails = (JwtUser) userDetailsService.loadUserByUsername(existingUser.getEmail());
				final String token = jwtTokenUtil.generateToken(userDetails, request);
				UserDto userDto=mapper.convertValue(existingUser, UserDto.class);
				data.put("user", userDto);
				data.put("token", token);
				response.put("data", data);
				response.put("status", "OK");
				response.put("code", "200");
				response.put("message", "Your account has been created successfully.");
				return new ResponseEntity<>(response, HttpStatus.OK);
			}
		}
	}
       
    @PostMapping(value = "/register")
	public ResponseEntity<Map<String, Object>> signup(@RequestBody @Valid UserDto userDtoReq, BindingResult result,
			HttpServletRequest request) {
		Map<String, Object> response = new HashMap<>();
		Map<String, Object> data = new HashMap<>();
		log.info("register Api Called");
		if (userDtoReq == null) {
			throw new BadUserRequest("Invalid Request");
		} else if (result.hasFieldErrors()) {
			throw new BadUserRequest(result.getFieldError().getDefaultMessage());
		} else {
			User existingUser=userService.findUserByEmailId(userDtoReq.getEmail());
			if(existingUser!=null) {
				throw new UniqueIdentityException("This Email Id already registered with us.");
			}else {
			    User user=userService.saveUser(userDtoReq);
			    UserDto userDto=mapper.convertValue(user, UserDto.class);
				data.put("user", userDto);
				response.put("data", data);
				response.put("status", "OK");
				response.put("code", "200");
				response.put("message", "Your account has been created successfully.");
				return new ResponseEntity<>(response, HttpStatus.OK);
			}

		}
	}
}
