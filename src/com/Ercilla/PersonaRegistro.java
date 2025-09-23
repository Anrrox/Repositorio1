package com.Ercilla;

public record PersonaRegistro(String nombre, String apellidos) {
    public String toString(){
        //Elbicho comento la linea de codigo inservible
        //System.out.println("Esta isntrucción es inservible");
        return "%s %s" .formatted(nombre, apellidos);
    }

}
