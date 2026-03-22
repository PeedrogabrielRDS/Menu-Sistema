package com.sgp.app;

import java.util.Scanner;

import com.sgp.app.modelo.Trem;
import com.sgp.app.util.Validacoes;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Trem trem = new Trem("Maglev L0", "Branco e Azul", 2012);
        int opcao;

        do {

            imprimirMenu();
            
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(trem.toString());
                    break;
                case 2:
                    alterarNome(trem, scanner);
                    break;
                case 3:
                    alterarCor(trem, scanner);
                    break;
                case 4:
                    trem.apito();
                    break;
                case 5:
                    alterarAnoProducao(trem, scanner);
                    break;
                case 6:
                    alterarQuantidadePassageiros(trem, scanner);
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados do trem");
        System.out.println("2. Alterar nome");
        System.out.println("3. Alterar cor");
        System.out.println("4. Mostrar apito");
        System.out.println("5. Alterar ano de produção");
        System.out.println("6. Alterar quantidade de passageiros");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("\nPor favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarNome(Trem trem, Scanner scanner) {
        System.out.print("\nDigite o novo nome: ");
        String novoNome = scanner.nextLine();

        if (Validacoes.nomeValido(novoNome)) {
            trem.setNome(novoNome);
            System.out.println("Nome alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErroNome(novoNome));
        }
    }

        public static void alterarCor(Trem trem, Scanner scanner) {
            System.out.print("\nDigite uma nova cor: ");
            String novaCor = scanner.nextLine();

            if (Validacoes.corValida(novaCor)) {
                trem.setCor(novaCor);
                System.out.println("Cor alterada com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroCor(novaCor));
            }
    }

    public static void alterarAnoProducao(Trem trem, Scanner scanner) {
        System.out.print("\nDigite um novo ano de produção para o trem: ");
        try {
            int novoAnoProducao = Integer.parseInt(scanner.nextLine());
            if (Validacoes.anoValido(novoAnoProducao)) {
                trem.setAnoproducao(novoAnoProducao);
                System.out.println("Ano de produção alterado com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroAno(novoAnoProducao));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um ano válido!");
        }
    }

    public static void alterarQuantidadePassageiros(Trem trem, Scanner scanner) {
        System.out.print("\nDigite uma nova quantidade de passageiros: ");
        try {
            int novaQuantidadePassageiros = Integer.parseInt(scanner.nextLine());
            if (Validacoes.lotacaoValida(novaQuantidadePassageiros)) {
                trem.setQuantidadePassageiros(novaQuantidadePassageiros);
                System.out.println("A quantidade de passageiros foi suportada!");
            } else {
                System.out.println(Validacoes.mensagemErroLotacao(novaQuantidadePassageiros));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, coloque uma quantidade de passageiros válida ou suportada pelo trem!");
        }
    }

}