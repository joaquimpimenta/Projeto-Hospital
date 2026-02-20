package model;

public class Administrador extends Usuario{

    public enum nivelAcesso{
        ADMIN,
        MEDICO,
        PACIENTE
    }

    public Administrador(String nome, String cpf, String email, String senha) {
        super(nome, cpf, email, senha);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Nome: " + nome + " | CPF: " + cpf + " | Email: " + email + " | Senha: " + senha);
    }

    @Override
    public String getSenha() {
        return super.getSenha();
    }

    @Override
    public String getNome() {
        return super.getNome();
    }

    @Override
    public String getEmail() {
        return super.getEmail();
    }

    @Override
    public String getCpf() {
        return super.getCpf();
    }

    @Override
    public void setSenha(String senha) {
        super.setSenha(senha);
    }

    @Override
    public void setNome(String nome) {
        super.setNome(nome);
    }

    @Override
    public void setEmail(String email) {
        super.setEmail(email);
    }

    @Override
    public void setCpf(String cpf) {
        super.setCpf(cpf);
    }


}
