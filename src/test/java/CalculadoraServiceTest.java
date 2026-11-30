import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculadoraServiceTest {
    @Test 
    void deveSomarEDobrarOResultado() {
        CalculadoraService service = new CalculadoraService();
        int resultado = service.somarEDobrar(2,3);
        assertEquals(10, resultado);
    }
}
