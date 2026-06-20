package sam.tiwari.MyFirstSpringApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import sam.tiwari.MyFirstSpringApp.models.Product;

@SpringBootApplication
public class MyFirstSpringAppApplication {

	public static void main(String[] args) {

		Product p1 = new Product();
		


		SpringApplication.run(MyFirstSpringAppApplication.class, args);
	}

}
