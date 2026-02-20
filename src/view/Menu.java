package view;

import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);

    public int menuNivelAcesso(){
        System.out.println("1. PACIENTE");
        System.out.println("2. MEDICO");
        System.out.println("3. ADMIN");
        int opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
    }

    public int menuPaciente(){
        System.out.println("1. Agendar consulta");
        System.out.println("2. Consultar histórico");
        System.out.println("3. Realizar pagamento");
        int opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
    }

    public int menuEscolhaDeConsulta(){
        System.out.println("SELECIONE O TIPO DE CONSULTA");
        System.out.println("1. Consulta Presencial");
        System.out.println("2. Consulta Online");
        System.out.println("3. Consulta Emergencia");
        int opcaoEscolhaConsulta = scanner.nextInt();
        scanner.nextLine();
        return opcaoEscolhaConsulta;
    }

    public int menuPagamento(){
        System.out.println("Selecione a sua forma de pagamento.");
        System.out.println("1. Pagamento Cartão");
        System.out.println("2. Pagamento Pix");
        System.out.println("3. Pagamento Dinheiro");
        int opcaoDePagamento = scanner.nextInt();
        scanner.nextLine();
        return opcaoDePagamento;
    }

    public void naoPossuiNenhumaConsulta(){
        System.out.println("Não possui nenhuma consula registra para efetuar o pagamento.");
    }

    public void consultaRemovidaDoSistema(){
        System.out.println("Consulta removida com sucesso.");
    }

    public void nenhumaConsultaEncontrada(){
        System.out.println("Não tem nenhuma consulta.");
    }

    public int codigoConsultaPresencial(){
        System.out.print("Digite o seu id da consulta: ");
        return scanner.nextInt();
    }

    public String dataConsultaPresencial(){
        System.out.println("Digite a data em que a consulta será realizada: ");
        return scanner.nextLine();
    }

    public double valorConsultaPresencial(){
        scanner.nextLine();
        System.out.print("O valor da consulta: R$");
        return scanner.nextDouble();
    }

    public String statusConsultaPresencial(){
        scanner.nextLine();
        System.out.print("O status da consulta: ");
        return scanner.nextLine();
    }

    public int nomeDoMedicoConsultaPresencial(){
        System.out.print("Digite o número da sala que será realizado a consulta: ");
        return scanner.nextInt();
    }

    public int menuMedico(){
        scanner.nextLine();
        System.out.println("1. Visualizar agenda");
        System.out.println("2. Finalizar consultas");
        int opcaoMedico = scanner.nextInt();
        scanner.nextLine();
        return opcaoMedico;
    }

    public int menuAdministrador(){
        System.out.println("1. Cadastrar médicos");
        System.out.println("2. Listar todos os atendimentos");
        int opcaoAdm = scanner.nextInt();
        scanner.nextLine();
        return opcaoAdm;
    }

}
