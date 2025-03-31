package com.bitebackhunger.donation_platform;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.sql.DataSource;
import java.sql.Connection;

@SpringBootApplication
public class DonationPlatformApplication  implements CommandLineRunner {
	private final DataSource dataSource;

	public DonationPlatformApplication(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	public static void main(String[] args) {
		SpringApplication.run(DonationPlatformApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		try (Connection conn = dataSource.getConnection()) {
			System.out.println("✅ Connected to Supabase PostgreSQL!");
			System.out.println("URL: " + conn.getMetaData().getURL());
		} catch (Exception e) {
			System.err.println("❌ Connection failed: " + e.getMessage());
		}
	}
}
