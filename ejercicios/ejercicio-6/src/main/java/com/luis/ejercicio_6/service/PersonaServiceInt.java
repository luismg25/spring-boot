package com.luis.ejercicio_6.service;

import com.luis.ejercicio_6.model.Persona;
import java.util.List;

public interface PersonaServiceInt {
    List<Persona> find(int count);
    Persona findOne();
}
