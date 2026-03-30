import org.junit.jupiter.api.Test;

import com.example.AcaoCarrinhoFactory;
import com.example.IAcaoCarrinho;

import static org.junit.jupiter.api.Assertions.*;

class AcaoCarrinhoFactoryTest {

    @Test
    void deveRetornarExcecaoParaAcaoInexistente() {
        try {
            IAcaoCarrinho acao = AcaoCarrinhoFactory.obterAcao("Pagamento");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Ação inexistente", e.getMessage());
        }
    }

}