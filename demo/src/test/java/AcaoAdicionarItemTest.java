import org.junit.jupiter.api.Test;

import com.example.AcaoCarrinhoFactory;
import com.example.IAcaoCarrinho;

import static org.junit.jupiter.api.Assertions.*;

class AcaoAdicionarItemTest {

    @Test
    void deveAdicionarItem() {
        IAcaoCarrinho acao = AcaoCarrinhoFactory.obterAcao("AdicionarItem");
        assertEquals("Item adicionado ao carrinho", acao.executar());
    }

    @Test
    void deveCancelarAdicionarItem() {
        IAcaoCarrinho acao = AcaoCarrinhoFactory.obterAcao("AdicionarItem");
        assertEquals("Adição de item cancelada", acao.cancelar());
    }
}