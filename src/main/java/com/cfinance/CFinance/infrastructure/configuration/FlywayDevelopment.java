package com.cfinance.CFinance.infrastructure.configuration;

import org.springframework.boot.autoconfigure.flyway.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("development")
public class FlywayDevelopment {

    @Bean
    public FlywayMigrationStrategy cleanMigration(){
        System.out.println("FLYWAY STRATEGY ....................");
        return flyway -> {

            try{
                flyway.clean();
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
            flyway.migrate();
        };
    }


}
