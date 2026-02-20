package model;

public class Medico extends Usuario{

    private String crm;
    private String especialidade;

    public Medico(String nome, String cpf, String email, String senha, String crm, String especialidade) {
        super(nome, cpf, email, senha);
        this.especialidade = especialidade;
        this.crm = crm;
    }

    @Override
    public String getCpf() {
        return super.getCpf();
    }

    @Override
    public String getEmail() {
        return super.getEmail();
    }

    @Override
    public String getNome() {
        return super.getNome();
    }

    @Override
    public String getSenha() {
        return super.getSenha();
    }

    public String getCrm() {
        return crm;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    @Override
    public void setCpf(String cpf) {
        super.setCpf(cpf);
    }

    @Override
    public void setEmail(String email) {
        super.setEmail(email);
    }

    @Override
    public void setNome(String nome) {
        super.setNome(nome);
    }

    @Override
    public void setSenha(String senha) {
        super.setSenha(senha);
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Nome: " + nome + " | CPF: " + cpf + " | Email: " + email + " | CRM: " + crm + " | Especialidade: " + especialidade);
    }
}
