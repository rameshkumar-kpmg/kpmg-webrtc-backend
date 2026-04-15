package com.webrtc.exception;

public class BadUserRequest extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8406965715351726249L;

	public BadUserRequest(String msg){
		super(msg);
	}
	
	public BadUserRequest(){
	}
}
