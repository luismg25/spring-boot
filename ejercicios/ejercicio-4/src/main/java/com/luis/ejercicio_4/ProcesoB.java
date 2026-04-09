package com.luis.ejercicio_4;

import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class ProcesoB implements CommandLineRunner {
    private final MessageService messageService;
    private final Faker faker;

    public ProcesoB(MessageService messageService, Faker faker) {
        this.messageService = messageService;
        this.faker = faker;
    }

    @Override
    public void run(String... args) throws Exception {
        String nombreClase = this.getClass().getName();
        // No funciona con Big Bang Theory así que lo he cambiado por Friends
        String frase = faker.friends().quote();
        messageService.showMessage("Ejecutando: " + nombreClase+ " | Frase: " + frase);
    }
}
