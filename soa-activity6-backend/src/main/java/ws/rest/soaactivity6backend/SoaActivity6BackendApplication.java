package ws.rest.soaactivity6backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "ws.rest.soaactivity6backend.repository")
@EntityScan(basePackages = "ws.rest.soaactivity6backend.entities")
public class SoaActivity6BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoaActivity6BackendApplication.class, args);
    }
}

