import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import br.com.feltex.utilizando.gradle.Cadastro;

public class CadastroTest {
    


    @Test
    public void validacaoIdadeTest() {
        //Arrange - prepara os dados do objeto
        Cadastro calc1 = new Cadastro("João", 15, "677.123.456-78");
        //Act - executa a ação (o que está sendo tentado)
        int resultado = calc1.validacaoIdade(calc1.getIdade());
        //Assert - verifica o resultado
        assertEquals(1, resultado, "A idade é inválida.");
    }

    @Test
    public void testeVerificaCPF() {
        //Arrange - prepara os dados do objeto
        Cadastro calc2 = new Cadastro("Maria", 25, "123.456.789-00");
         //Act - executa a ação (o que está sendo tentado)
        int resultado = calc2.verificaNumerosCPF(calc2.getCPF());
        //Assert - verifica o resultado
        assertEquals(14,resultado, "O CPF é inválido. Quantidade de caracteres incorreta.");
    }

    @Test
    public void testeVerificaCPFeIgual() {
        //Arrange - prepara os dados do objeto
        Cadastro calc3 = new Cadastro("Carlos", 30, "433.333.221-09");
        Cadastro calc4 = new Cadastro("Ana", 22, "433.333.221-09");
         //Act - executa a ação (o que está sendo tentado)
        assertNotEquals(calc3.getCPF(), calc4.getCPF(), "Erro: os CPFs das pessoas devem ser diferentes!");
    }
}
