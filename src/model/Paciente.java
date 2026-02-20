package model;

import java.util.List;

public class Paciente extends Usuario{



    public Paciente(String nome, String cpf, String email, String senha) {
        super(nome, cpf, email, senha);
    }

    @Override
    public void exibirInfo() {

    }
}
