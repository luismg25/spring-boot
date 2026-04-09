package com.luis.ejercicio_5.service;

import com.luis.ejercicio_5.model.Persona;
import net.datafaker.Faker;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@Service
public class PersonaService implements PersonaServiceInt {
    private final Faker faker;

    public PersonaService(Faker faker) {
        this.faker = faker;
    }

    @Override
    public Persona findOne() {
        LocalDate fechaCum = faker.date()
                .birthday(18, 80)
                .toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        return new Persona(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.idNumber().valid(),
                fechaCum
        );
    }

    @Override
    public List<Persona> find(int count) {
        List<Persona> personas = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            personas.add(findOne());
        }
        return personas;
    }
}