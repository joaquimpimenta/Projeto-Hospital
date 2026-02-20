package main;

import service.Gerenciar;
import view.Menu;

public class Main {
    public static void main(String[] args){

       Gerenciar gerenciar = new Gerenciar();
       Menu menu = new Menu();
       int opcao = 1;

       do{
           opcao = menu.menuNivelAcesso();
           gerenciar.gerenciarAcesso(opcao, menu);

       } while (opcao != 0);

    }

}
