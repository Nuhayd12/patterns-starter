package com.upgrad.patterns.Authentication;

import com.upgrad.patterns.Middleware.AuthenticationProcessor;
import com.upgrad.patterns.Middleware.BasicAuthProcessor;
import com.upgrad.patterns.Middleware.JwtAuthProcessor;

import javax.servlet.http.HttpServletRequest;

public class Authenticator {
	
//create a public static method GetAuthProcessor of the return type AuthenticationProcessor
	public static AuthenticationProcessor GetAuthProcessor() {
		// create an object of type JwtAuthProcessor
		// Chain Authentication processors, first JWT processor is to be used first and then basic auth procesor
		BasicAuthProcessor basicProcessor = new BasicAuthProcessor(null);
		JwtAuthProcessor jwtProcessor = new JwtAuthProcessor(basicProcessor);
		// return the object
		return jwtProcessor;
	}

    public static AuthenticationProvider GetAuthProvider(HttpServletRequest request)
    {
        String authHeader = request.getHeader("Authorization"); // For authorization purpose!
        if(authHeader != null) {
            if(authHeader.startsWith("Bearer ")) {
                return new JwtAuthProvider(authHeader);
            } else if(authHeader.startsWith("Basic ")) {
                // Handle standard Basic Auth
                String base64Credentials = authHeader.substring(6);
                try {
                    String credentials = new String(java.util.Base64.getDecoder().decode(base64Credentials));
                    String[] parts = credentials.split(":", 2);
                    if(parts.length == 2) {
                        return new BasicAuthProvider(parts[0], parts[1]);
                    }
                } catch(Exception e) {
                    // If invalid base64 format then enter hereee!
                }
            }
        }
        // Fallback to custom headers 
        return new BasicAuthProvider(request.getHeader("Username"), request.getHeader("Password"));
    }
}
