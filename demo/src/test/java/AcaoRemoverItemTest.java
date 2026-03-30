import org.junit.jupiter.api.Test;

import com.example.AcaoCarrinhoFactory;
import com.example.IAcaoCarrinho;

import static org.junit.jupiter.api.Assertions.*;

class AcaoRemoverItemTest {

    @Test
    void deveRemoverItem() {
        IAcaoCarrinho acao = AcaoCarrinhoFactory.obterAcao("RemoverItem");
        assertEquals("Item removido do carrinho", acao.executar());
    }

    @Test
    void deveCancelarRemoverItem() {
        IAcaoCarrinho acao = AcaoCarrinhoFactory.obterAcao("RemoverItem");
        assertEquals("Remoção de item cancelada", acao.cancelar());
    }
}