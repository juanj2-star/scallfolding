package co.edu.umanizales.soccerteam_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class SoccerteamApiApplication extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(SoccerteamApiApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(SoccerteamApiApplication.class, args);
    }
}
