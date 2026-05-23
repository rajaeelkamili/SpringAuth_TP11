package ma.fstg.security.spring_security_jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "ma.fstg.security")
@EnableJpaRepositories(basePackages = "ma.fstg.security.repositories")
@EntityScan(basePackages = "ma.fstg.security.entities")
public class SpringSecurityJpaApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityJpaApplication.class, args);
    }
}