package com.luis.ejercicio_6.model;

import java.time.LocalDate;

public class Prediccion {
    private LocalDate fecha;
    private int probabilidadPrecipitacion;
    private int tempMin;
    private int tempMax;
    private int nivelUV;

    public Prediccion(LocalDate fecha, int probabilidadPrecipitacion, int tempMin, int tempMax, int nivelUV) {
        this.fecha = fecha;
        this.probabilidadPrecipitacion = probabilidadPrecipitacion;
        this.tempMin = tempMin;
        this.tempMax = tempMax;
        this.nivelUV = nivelUV;
    }

    public LocalDate getFecha() { return fecha; }
    public int getProbabilidadPrecipitacion() { return probabilidadPrecipitacion; }
    public int getTempMin() { return tempMin; }
    public int getTempMax() { return tempMax; }
    public int getNivelUV() { return nivelUV; }
}