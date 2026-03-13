package servicio_Carros.main;

import servicio_Carros.model.*;
import servicio_Carros.factory.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        List<Vehiculo> vehiculos = new ArrayList<>();

        String[] marcas = {"Toyota", "Mazda", "Chevrolet"};
        String[] modelos = {"Corolla", "CX5", "Spark"};
        String[] colores = {"Rojo", "Negro", "Blanco"};

        Random random = new Random();

        int cantidad = 4000000;

        for (int i = 0; i < cantidad; i++) {

            String marca = marcas[random.nextInt(marcas.length)];
            String modelo = modelos[random.nextInt(modelos.length)];
            String color = colores[random.nextInt(colores.length)];

            VehiculoTipo tipo = VehiculoTipoFactory.getTipo(marca, modelo, color);

            Vehiculo v = new Vehiculo(
                    "MAT" + i,
                    random.nextFloat() * 100,
                    random.nextFloat() * 100,
                    random.nextFloat() * 360,
                    tipo
            );

            vehiculos.add(v);
        }

        System.out.println("Vehiculos creados: " + vehiculos.size());
    }
}