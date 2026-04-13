package primerparcial2;

import java.util.ArrayList;

public class calculadoraPromedio {

    public double calcularPromedio(ArrayList<Integer> numeros){
        if (numeros.isEmpty()) {
            return 0;
        }

        int suma = 0;
        for (int num : numeros) {
            suma += num;
        }

        return suma / numeros.size();
    }
}