import static org.junit.jupiter.api.Assertions.assertEquals;

import java.beans.Transient;

import org.junit.jupiter.api.Test;

public class AppTest {
    @Test
    void deveSomarDoisNumeros(){
        assertEquals(5, App.soma(2,3));
    }

}
