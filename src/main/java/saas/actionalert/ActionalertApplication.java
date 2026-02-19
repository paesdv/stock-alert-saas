package saas.actionalert;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ActionalertApplication {

	public static void main(String[] args) {
		SpringApplication.run(ActionalertApplication.class, args);
	}

}
