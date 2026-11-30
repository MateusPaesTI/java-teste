import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

public class AppE2ETest {
    @Test
    void deveExecutarAplicacaoCompleta() throws Exception{
        ByteArrayOutputStream saida = new ByteArrayOutputStream();
        PrintStream saidaOriginal = System.out;
        System.setOut(new PrintStream(saida));
        try {
            App.main(new String[]{});
        } finally {
            System.setOut(saidaOriginal);
        }
        String resultado = saida.toString();
        assertTrue(resultado.contains("Hello, Git!"));
        assertTrue(resultado.contains("5"));
    }
}
