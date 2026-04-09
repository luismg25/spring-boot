package com.luis.ejercicio_2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class ProcesoA implements CommandLineRunner {
    private final MessageService messageService;

    public ProcesoA(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    public void run(String... args) throws Exception {
        String nombreClase = this.getClass().getName();
        messageService.showMessage("Ejecutando: " + nombreClase);
    }
}