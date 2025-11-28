package ma.simo.discaveryservices;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class DiscaveryServicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiscaveryServicesApplication.class, args);
    }

}
