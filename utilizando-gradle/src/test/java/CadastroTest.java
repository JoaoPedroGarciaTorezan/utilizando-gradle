import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import br.com.feltex.utilizando.gradle.Cadastro;

@DisplayName("Testes de Cadastro de Pessoas")
public class CadastroTest {

    private Cadastro cadastro1;
    private Cadastro cadastro2;

    // Monta o estado inicial para que cada teste comece do zero
    @BeforeEach
    void configurar() {
        cadastro1 = new Cadastro("João",   15, "677.123.456-78");
        cadastro2 = new Cadastro("Maria",  25, "123.456.789-00");
        System.out.println(">>> [BeforeEach] Cadastros criados para o teste.");
    }
    // Libera recursos e garante isolamento entre os testes
    @AfterEach
    void limpar() {
        cadastro1 = null;
        cadastro2 = null;
        System.out.println("<<< [AfterEach] Cadastros liberados após o teste.\n");
    }

    // assertEquals: verifica se dois valores são IGUAIS
    @Test
    @DisplayName("assertEquals: idade menor que 18 deve retornar 0 (inválida)")
    void validacaoIdadeMenorQueDezOitoTest() {
        // Arrange — João tem 15 anos (criado no @BeforeEach)

        // Act
        int resultado = cadastro1.validacaoIdade(cadastro1.getIdade());

        // Assert
        assertEquals(0, resultado,
            "idade inválida.");
    }

    @Test
    @DisplayName("assertEquals: CPF com 14 caracteres deve ser considerado válido")
    void verificaTamanhoCPFValidoTest() {
        // Arrange — CPF de Maria: "123.456.789-00" → 14 caracteres (criado no @BeforeEach)

        // Act
        int resultado = cadastro2.verificaNumerosCPF(cadastro2.getCPF());

        // Assert
        assertEquals(14, resultado,
            "CPF inválido.");
    }

    // assertTrue / assertFalse: Verifica se uma condição booleana é verdadeira ou falsa

    @Test
    @DisplayName("assertTrue: CPF idêntico ao cadastro deve ser reconhecido como igual")
    void verificaCPFIgualTrueTest() {
        // Arrange — CPF de João é "677.123.456-78" (criado no @BeforeEach)

        // Act
        boolean resultado = cadastro1.verificaCPFIgual("677.123.456-78");

        // Assert
        assertTrue(resultado,
            "CPF diferente do cadastrado");
    }

    // assertThrows: Verifica se o código lança a exceção esperada
    @Test
    @DisplayName("assertThrows: criar cadastro com idade negativa deve lançar IllegalArgumentException")
    void deveLancarExcecaoSeIdadeForNegativaTest() {
        // Arrange + Act + Assert
        IllegalArgumentException excecao = assertThrows(
            IllegalArgumentException.class,
            () -> new Cadastro("Lucas", -5, "321.654.987-00"),
            "Idade negativa deve lançar IllegalArgumentException."
        );

        // Verifica a mensagem da exceção
        assertEquals(
            "Idade não pode ser negativa.",
            excecao.getMessage(),
            "A mensagem da exceção deve indicar que a idade é inválida."
        );
    }
}