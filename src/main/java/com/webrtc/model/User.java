package com.webrtc.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class User implements Serializable {

	private static final long serialVersionUID = -7016888389920150869L;
	/// its not be Serialize

	public static final PasswordEncoder PASSWORD_ENCODER = new BCryptPasswordEncoder();
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

	private String name;
    private String email;
    private String password;
    
    private LocalDateTime lastPasswordResetDate;
    private LocalDateTime createdAt;
    private String role;
    private int status;
    
	public static PasswordEncoder getPasswordEncoder() {
		return PASSWORD_ENCODER;
	}
}
