package grp2.cricketcrudproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EntityScan("com.tka.entity")
@ComponentScan("com.tka")
public class CricketcrudprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(CricketcrudprojectApplication.class, args);
		System.err.println("IPL CRICKET PROJECT");
	}

}
