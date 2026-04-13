import org.junit.Test;
import static org.junit.Assert.*;

import primerparcial.password;

public class passwordTest {

    @Test
    public void passwordValido() {
        password password = new password();
        assertTrue("Debería ser válido", password.validarPassword("Password1"));
    }

    @Test
    public void passwordSinMayuscula() {
        password password = new password();
        assertFalse("No tiene mayúscula", password.validarPassword("password1"));
    }

    @Test
    public void passwordSinNumero() {
        password password = new password();
        assertFalse("No tiene número", password.validarPassword("Password"));
    }

    @Test
    public void passwordMuyCorto() {
        password password = new password();
        assertFalse("Muy corto", password.validarPassword("Pas1"));
    }
    
    @Test
    public void passwordVacio() {
        password password = new password();
        assertFalse("password vacio", password.validarPassword(" "));
    }
}