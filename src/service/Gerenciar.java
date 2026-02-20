package service;

import model.Consulta;
import model.ConsultaPresencial;
import model.PagamentoCartao;
import model.Usuario;
import view.Menu;

import java.util.ArrayList;
import java.util.List;

public class Gerenciar {
    List<Consulta> consultaList;

    public Gerenciar(){
        consultaList = new ArrayList<>();
    }

    public void gerenciarAcesso(int opcao, Menu menu){
       switch (opcao){
           case 1 -> {
               int opcaoPaciente = menu.menuPaciente();

               if(opcaoPaciente == 1){

                   int opcaoPacienteEscolha = menu.menuEscolhaDeConsulta();

                   if(opcaoPacienteEscolha == 1) {

                       int codigo = menu.codigoConsultaPresencial();
                       String data = menu.dataConsultaPresencial();
                       double valor = menu.valorConsultaPresencial();
                       int sala = menu.nomeDoMedicoConsultaPresencial();

                       Consulta consulta = new ConsultaPresencial(codigo, data, valor, sala);
                       consultaList.add(consulta);
                       break;
                   }
               } else if (opcaoPaciente == 2) {

                   for (Consulta c : consultaList) {
                       if (c instanceof ConsultaPresencial) {
                           ConsultaPresencial consultaPresencial = (ConsultaPresencial) c;
                           System.out.println(c.detalhesConsulta());
                           break;
                       }
                   }
               } else if (opcaoPaciente == 3){

                int opcaoPagarConsulta = menu.menuPagamento();

                if(opcaoPagarConsulta == 1){

                    if(consultaList.isEmpty()){
                        menu.naoPossuiNenhumaConsulta();
                    } else {
                        PagamentoCartao pagamentoCartao = new PagamentoCartao();
                        pagamentoCartao.processarPagamento(225.00);

                        for(int i = 0; i < consultaList.size(); i++){
                            consultaList.remove(i);
                            menu.consultaRemovidaDoSistema();
                        }
                    }
                  }
               }
           }
           case 2 -> {
               menu.menuMedico();
               break;
           }

           case 3 -> {
               menu.menuAdministrador();
               break;
           }
       }
    }
}
