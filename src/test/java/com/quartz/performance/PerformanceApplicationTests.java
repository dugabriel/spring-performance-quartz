package com.quartz.performance;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
	"spring.datasource.url=jdbc:postgresql://localhost:5432/quartz_db",
	"spring.datasource.username=quartz_user",
	"spring.datasource.password=quartz_password"
})
class PerformanceApplicationTests {

	@Test
	void contextLoads() {
	}

}
