package com.example;

public class AcaoFinalizarCompra implements IAcaoCarrinho {

    public String executar() {
        return "Compra finalizada com sucesso";
    }

    public String cancelar() {
        return "Finalização da compra cancelada";
    }
}