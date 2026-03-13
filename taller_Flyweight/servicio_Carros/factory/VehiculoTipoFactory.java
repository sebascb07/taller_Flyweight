package servicio_Carros.factory;

import servicio_Carros.model.VehiculoTipo;
import java.util.HashMap;
import java.util.Map;

public class VehiculoTipoFactory {

    private static Map<String, VehiculoTipo> tipos = new HashMap<>();

    public static VehiculoTipo getTipo(String marca, String modelo, String color) {

        String key = marca + "-" + modelo + "-" + color;

        if (!tipos.containsKey(key)) {
            tipos.put(key, new VehiculoTipo(marca, modelo, color));
        }

        return tipos.get(key);
    }
}