package com.webrtc.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.webrtc.security.JwtConfig;
import com.webrtc.security.JwtTokenAuthenticationFilter;
import com.webrtc.security.JwtTokenUtil;
import com.webrtc.security.UserDetailService;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpMethod;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true, jsr250Enabled = true) // Boot 3.x
public class WebApplicationSecurityConfig {

	@Autowired
	private JwtConfig jwtConfig;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@Autowired
	private UserDetailService userDetailService;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())
		.cors(Customizer.withDefaults()) // ✅ THIS IS MISSING // cross origian machach as configure in blew last method
		
		.exceptionHandling(ex -> ex
				.authenticationEntryPoint((req, rsp, e) -> rsp.sendError(HttpServletResponse.SC_UNAUTHORIZED)))

		// add JWT filter
		.addFilterAfter(
				new JwtTokenAuthenticationFilter(jwtConfig, userDetailService, jwtTokenUtil),//, cryptoAES128),
				UsernamePasswordAuthenticationFilter.class)

		.authorizeHttpRequests(
						auth -> auth
						.requestMatchers("/ws/**").permitAll()
						.requestMatchers("/auth/**").permitAll()
//						.requestMatchers("/signal/**").permitAll()
						.anyRequest().authenticated());
		
		return http.build();
	}

	@Bean
	public WebSecurityCustomizer webSecurityCustomizer() {
		return (web) -> web.ignoring()
				.requestMatchers(HttpMethod.GET, "/", "/*.html", "/favicon.ico", "/**/*.html", "/swagger-ui.html#/",
						"/v2/api-docs/", "/**/*.jsp", "/**/*.css", "/**/*.js", "/**/*.png", "/**/*.jpg", "/**/*.jpeg",
						"/**/*.JPG", "/**/*.gif", "/**/*.map", "/fonts/**", "/js/**", "css/**", "/images/**",
						"/frontend/app/static/**")
				.and().ignoring().requestMatchers("/h2-console/**");
	}

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

	    CorsConfiguration config = new CorsConfiguration();

	    config.setAllowCredentials(true);
//	    config.setAllowedOrigins(List.of("*"));
	    config.setAllowedOrigins(List.of("http://localhost:3000","http://10.233.135.141:3000"
	    		,"https://stamina-coherent-riding.ngrok-free.dev"));	    	    
	    config.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS","PATCH"));
	    config.setAllowedHeaders(List.of("*"));

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", config);

	    return source;
	}

}
