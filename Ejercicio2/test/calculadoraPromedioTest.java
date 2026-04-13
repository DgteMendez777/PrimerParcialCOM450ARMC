import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import primerparcial2.calculadoraPromedio;

public class calculadoraPromedioTest {

    calculadoraPromedio promedio = new calculadoraPromedio();

    @Test
    public void listaPositivos() {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);
        numeros.add(40);

        assertEquals(25.0, promedio.calcularPromedio(numeros), 0.001);
    }

    @Test
    public void listaNegativos() {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(-10);
        numeros.add(-20);
        numeros.add(-30);

        assertEquals(-20.0, promedio.calcularPromedio(numeros), 0.001);
    }

    @Test
    public void listaMixta() {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(5);
        numeros.add(-5);
        numeros.add(10);
        numeros.add(-10);

        assertEquals(0.0, promedio.calcularPromedio(numeros), 0.001);
    }

    @Test
    public void unSoloElemento() {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(100);

        assertEquals(100.0, promedio.calcularPromedio(numeros), 0.001);
    }

    @Test
    public void listaVacia() {
        ArrayList<Integer> numeros = new ArrayList<>();

        assertEquals(0.0, promedio.calcularPromedio(numeros), 0.001);
    }
}