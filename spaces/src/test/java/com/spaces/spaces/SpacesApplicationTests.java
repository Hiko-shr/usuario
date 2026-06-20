package com.spaces.spaces;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class SpacesApplicationTests {

    @Test
    void contextLoads() {
    }

    // SE AGREGA PARA EL 100%
	@Test
	void mainEjecutaAplicacion() {
		SpacesApplication.main(new String[] {});
	}
}