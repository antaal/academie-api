package sn.supdeco.academie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class AcademieApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(AcademieApiApplication.class, args);
	}
}