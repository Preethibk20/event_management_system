package com.eventmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EventManagerApplication {

	static {
		loadEnv();
	}

	public static void main(String[] args) {
		SpringApplication.run(EventManagerApplication.class, args);
	}

	private static void loadEnv() {
		try {
			java.nio.file.Path envPath = java.nio.file.Paths.get(".env");
			if (java.nio.file.Files.exists(envPath)) {
				java.util.List<String> lines = java.nio.file.Files.readAllLines(envPath, java.nio.charset.StandardCharsets.UTF_8);
				for (String line : lines) {
					line = line.trim();
					if (line.isEmpty() || line.startsWith("#")) {
						continue;
					}
					int eqIdx = line.indexOf('=');
					if (eqIdx > 0) {
						String key = line.substring(0, eqIdx).trim();
						String value = line.substring(eqIdx + 1).trim();
						// Remove surrounding quotes if present
						if ((value.startsWith("\"") && value.endsWith("\"")) ||
							(value.startsWith("'") && value.endsWith("'"))) {
							value = value.substring(1, value.length() - 1).trim();
						}
						// Only set if not already defined in system properties (command line)
						if (System.getProperty(key) == null) {
							System.setProperty(key, value);
							System.out.println("Loaded env variable from .env: " + key);
							if ("MONGODB_URI".equals(key)) {
								System.setProperty("spring.mongodb.uri", value);
								System.setProperty("spring.data.mongodb.uri", value);
							}
						}
					}
				}
			} else {
				System.out.println(".env file not found, using default configuration.");
			}
		} catch (java.io.IOException e) {
			System.err.println("Warning: Failed to load .env file: " + e.getMessage());
		}
	}

}
