package com.snhu.sslserver;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class ServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServerApplication.class, args);
	}

}

@RestController
class ServerController {

	// SHA-256 is a collision-resistant hash from the SHA-2 family (Java standard name "SHA-256").
	private static final String ALGORITHM = "SHA-256";

	// Unique data string containing my first and last name.
	private static final String DATA = "Hello Robert Wilburn!";

	// RESTful route that returns the data string, the algorithm used, and its checksum.
	// Limited to GET because this endpoint only reads data.
	@RequestMapping(value = "/hash", method = RequestMethod.GET)
	public String myHash() {
		String checksum = generateChecksum(DATA);
		return "<p>data: " + DATA + "</p>"
				+ "<p>Name of Cipher Algorithm Used: " + ALGORITHM
				+ " &nbsp; CheckSum Value: " + checksum + "</p>";
	}

	// Generates a hex-encoded checksum of the input using MessageDigest.
	private String generateChecksum(String input) {
		try {
			// 1. Create a MessageDigest object initialized with the SHA-256 algorithm.
			MessageDigest md = MessageDigest.getInstance(ALGORITHM);
			// 2. Hash the UTF-8 bytes of the data string with digest().
			byte[] hash = md.digest(input.getBytes(StandardCharsets.UTF_8));
			// 3. Convert the hash bytes to a hexadecimal string.
			return bytesToHex(hash);
		} catch (NoSuchAlgorithmException e) {
			// Every Java platform is required to support SHA-256, so this should never happen.
			// Fail without exposing internal details to the client.
			throw new IllegalStateException("Checksum algorithm unavailable");
		}
	}

	// Converts a byte array to a lowercase hexadecimal string (two characters per byte).
	private static String bytesToHex(byte[] bytes) {
		StringBuilder hex = new StringBuilder(bytes.length * 2);
		for (byte b : bytes) {
			hex.append(String.format("%02x", b));
		}
		return hex.toString();
	}
}
