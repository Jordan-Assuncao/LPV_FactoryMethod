package com.example;

public class AcaoLimparCarrinho implements IAcaoCarrinho{

    public String executar() {
        return "Carrinho esvaziado";
    }

    public String cancelar() {
        return "Limpeza do carrinho cancelada";
    }
}
