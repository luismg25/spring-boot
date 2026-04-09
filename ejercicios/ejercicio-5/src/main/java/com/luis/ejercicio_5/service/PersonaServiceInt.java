package com.luis.ejercicio_5.service;

import com.luis.ejercicio_5.model.Persona;
import java.util.List;

public interface PersonaServiceInt {
    List<Persona> find(int count);
    Persona findOne();
}
