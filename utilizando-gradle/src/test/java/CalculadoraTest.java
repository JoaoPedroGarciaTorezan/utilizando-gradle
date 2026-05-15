import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import br.com.feltex.utilizando.gradle.Calculadora;

public class CalculadoraTest {
    


    @Test
    public void testeSoma() {
        Calculadora calc = new Calculadora();
        int resultado = calc.soma(6, 7);
        Assertions.assertThat(resultado).isEqualTo(13);
    }

    @Test
    public void testeIsPar() {
        Calculadora calc = new Calculadora();
        boolean resultado = calc.isPar(4 );
        Assertions.assertThat(resultado).isTrue();
    }
}
