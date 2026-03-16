package com.triladcapitalsolution.trading;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

// Loads the full Spring context using H2 in-memory DB (test profile) instead of MySQL
@SpringBootTest
@ActiveProfiles("test")
class TriladcapitalsolutionApplicationTests {

	@Test
	void contextLoads() {
	}

}
