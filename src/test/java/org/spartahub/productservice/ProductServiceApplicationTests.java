package org.spartahub.productservice;

import org.junit.jupiter.api.Test;
import org.spartahub.productservice.test.MockUser;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProductServiceApplicationTests {

	@Test
    @MockUser(roles={"HUB_MANAGER", "MASTER"})
	void contextLoads() {
	}

}
