package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringYatzyApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringYatzyApplication.class, args);
        YatzyGame game = new YatzyGame();
        game.play();

        new SimulationAverage().runSimulation(10_000);

    }
}
