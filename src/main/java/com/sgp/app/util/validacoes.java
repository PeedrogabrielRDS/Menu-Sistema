package com.sgp.app.util;

public class Validacoes {

    private Validacoes() {
    }

    // ------------------------------- NOME ---------------------------------------------------

    /**
        * @param nome
        * @return
    */

    public static boolean nomeValido(String nome) {
        return !(nome == null || nome.trim().isEmpty() || !(nome.matches("^[a-zA-Z0-9 ]*$")));
    }

    /**
        * @param nome
        * @return
    */

    public static String mensagemErroNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: O nome não pode estar vazio!";
        } else if (!(nome.matches("^[a-zA-Z0-9 ]*$"))) {
            return "Erro: O nome não pode conter caracteres especiais!";
        }
        return "";
    }

    // ------------------------------- COR ---------------------------------------------------

    /**
        * @param cor
        * @return
    */

    public static boolean corValida(String cor) {
        return !(cor == null || cor.trim().isEmpty() || !(cor.matches("^[a-zA-Z ]+$")));
    }

    /**
        * @param cor
        * @return
    */

    public static String mensagemErroCor(String cor) {
        if (cor == null || cor.trim().isEmpty()) {
            return "Erro: O nome da cor não pode estar vazio!";
        } else if (!(cor.matches("^[a-zA-Z ]+$"))) {
            return "Erro: O nome da cor não pode conter números e nem caracteres especiais!";
        }
        return "";
    }

    // ------------------------------- anoProducao ---------------------------------------------------

    /**
        * @param anoProducao
        * @return
    */

    public static boolean anoValido(int anoProducao) {
        return anoProducao >= 1804 && anoProducao <= 2026;
    }

    /**
        * @param anoProducao
        * @return
    */
    
    public static String mensagemErroAno(int anoProducao) {
        if (anoProducao < 1804) {
            return "Erro: Não existe nenhum trem antes de 1804.";
        } else if (anoProducao > 2026) {
            return "Erro: Ano inválido!";
        }
        return "";
    }

    // ------------------------------- lotacaoMaxima ---------------------------------------------------

    /**
        * @param lotacaoMaxima
        * @return
    */

    public static boolean lotacaoValida(int lotacaoMaxima) {
        return lotacaoMaxima >= 1 && lotacaoMaxima <= 2600;
    }

    /**
        * @param lotacaoMaxima
        * @return
    */
    
    public static String mensagemErroLotacao(int lotacaoMaxima) {
        if (lotacaoMaxima > 2600) {
            return "Erro: Lotação Máxima Ultrapassada!";
        } else if (lotacaoMaxima < 1) {
            return "Erro: Nenhum passageiro a bordo.";
        }
        return "";
    }
}