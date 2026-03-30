import org.junit.jupiter.api.Test;

import com.example.AcaoCarrinhoFactory;
import com.example.IAcaoCarrinho;

import static org.junit.jupiter.api.Assertions.*;

class AcaoLimparCarrinhoTest {

    @Test
    void deveLimparCarrinho() {
        IAcaoCarrinho acao = AcaoCarrinhoFactory.obterAcao("LimparCarrinho");
        assertEquals("Carrinho esvaziado", acao.executar());
    }

    @Test
    void deveCancelarLimparCarrinho() {
        IAcaoCarrinho acao = AcaoCarrinhoFactory.obterAcao("LimparCarrinho");
        assertEquals("Limpeza do carrinho cancelada", acao.cancelar());
    }
}