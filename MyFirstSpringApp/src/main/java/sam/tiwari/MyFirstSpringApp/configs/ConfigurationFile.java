package sam.tiwari.MyFirstSpringApp.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class ConfigurationFile {
    @Bean
    public RestTemplate getRestTemplate(){
        return new RestTemplate();
    }

//      @Configuration → tells Spring this class contains bean definitions
//      @Bean → marks a method whose return value should be managed by Spring
//      RestTemplate → Spring’s HTTP client for calling external APIs.
//      Method name does not matter for injection
//      Return type (RestTemplate) does matter
}
