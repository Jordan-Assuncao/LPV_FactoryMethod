import org.junit.jupiter.api.Test;

import com.example.AcaoCarrinhoFactory;
import com.example.IAcaoCarrinho;

import static org.junit.jupiter.api.Assertions.*;

class AcaoFinalizarCompraTest {

    @Test
    void deveFinalizarCompra() {
        IAcaoCarrinho acao = AcaoCarrinhoFactory.obterAcao("FinalizarCompra");
        assertEquals("Compra finalizada com sucesso", acao.executar());
    }

    @Test
    void deveCancelarFinalizarCompra() {
        IAcaoCarrinho acao = AcaoCarrinhoFactory.obterAcao("FinalizarCompra");
        assertEquals("Finalização da compra cancelada", acao.cancelar());
    }
}
