package com.erp.back;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "app.jwt.secret=test-jwt-signing-key-with-at-least-32-bytes")
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

}
