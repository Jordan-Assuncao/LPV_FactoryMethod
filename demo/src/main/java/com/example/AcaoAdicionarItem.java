package com.example;

public class AcaoAdicionarItem implements IAcaoCarrinho {

    public String executar() {
        return "Item adicionado ao carrinho";
    }

    public String cancelar() {
        return "Adição de item cancelada";
    }
}