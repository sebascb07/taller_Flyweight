package servicio_Carros.model;

public class Vehiculo {

    private String matricula;
    private float posicionX;
    private float posicionY;
    private float velocidad;

    private VehiculoTipo tipo;

    public Vehiculo(String matricula, float x, float y, float velocidad, VehiculoTipo tipo) {
        this.matricula = matricula;
        this.posicionX = x;
        this.posicionY = y;
        this.velocidad = velocidad;
        this.tipo = tipo;
    }

    public void mostrar() {

        tipo.mostrarInfo();

        System.out.println(
            "Matricula: " + matricula +
            " Posicion: (" + posicionX + "," + posicionY + ")" +
            " Velocidad: " + velocidad
        );
    }
}