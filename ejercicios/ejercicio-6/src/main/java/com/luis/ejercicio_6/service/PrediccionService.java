package com.luis.ejercicio_6.service;

import com.luis.ejercicio_6.model.Prediccion;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class PrediccionService implements PrediccionServiceInt {
    private final Random random = new Random();

    @Override
    public List<Prediccion> getPrevisionSemana() {
        List<Prediccion> semana = new ArrayList<>();
        LocalDate hoy = LocalDate.now();

        for (int i = 0; i < 7; i++) { //
            semana.add(new Prediccion(
                    hoy.plusDays(i),
                    random.nextInt(101),      // Probabilidad 0-100% [cite: 82]
                    random.nextInt(11),       // Min 0-10
                    10 + random.nextInt(11),  // Max 10-20
                    random.nextInt(6)         // UV 0-5 [cite: 84]
            ));
        }
        return semana;
    }
}
