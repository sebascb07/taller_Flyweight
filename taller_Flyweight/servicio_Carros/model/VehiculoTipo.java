package servicio_Carros.model;

public class VehiculoTipo {

    private String marca;
    private String modelo;
    private String color;

    public VehiculoTipo(String marca, String modelo, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + marca + 
                           " Modelo: " + modelo + 
                           " Color: " + color);
    }
}