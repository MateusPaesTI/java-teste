import static org.junit.jupiter.api.Assertions.assertEquals;

import java.beans.Transient;

import org.junit.jupiter.api.Test;

public class AppTest {
    @Test
    void deveSomarDoisNumeros(){
        assertEquals(5, App.soma(2,3));
    }

    @Test
    void deveSomarNumeroPositivoNegativo(){
        assertEquals(2, App.soma(5, -3));
    }

    @Test 
    void deveSomarDoisNumerosNegativos() {
        assertEquals(-5, App.soma(-2, -3));
    }

    @Test 
    void deveSomarComZero(){
        assertEquals(5, App.soma(5,0));
    
    }
}
