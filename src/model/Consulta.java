package model;

public abstract class Consulta{

    Paciente p;
    Medico m;

    public enum status{
        AGUARDO,
        ANDAMENTO,
        FINALIZADO,
    }

    protected int codigo;
    protected String data;
    protected double valor;

    public abstract String detalhesConsulta();

    public Consulta(int codigo, String data, double valor){
        this.codigo = codigo;
        this.data = data;
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getData() {
        return data;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public abstract void agendarConsulta();
    public abstract void finalizarConsulta();

    public abstract String toString();
}
