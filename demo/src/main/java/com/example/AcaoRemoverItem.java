package com.example;

public class AcaoRemoverItem implements IAcaoCarrinho {

    public String executar() {
        return "Item removido do carrinho";
    }

    public String cancelar() {
        return "Remoção de item cancelada";
    }
}
