package com.example;

public class AcaoCarrinhoFactory {

    public static IAcaoCarrinho obterAcao(String acao) {
        Class classe = null;
        Object objeto = null;

        try {
            classe = Class.forName("com.example.Acao" + acao);
            objeto = classe.newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Ação inexistente");
        }

        if (!(objeto instanceof IAcaoCarrinho)) {
            throw new IllegalArgumentException("Ação inválida");
        }

        return (IAcaoCarrinho) objeto;
    }
}