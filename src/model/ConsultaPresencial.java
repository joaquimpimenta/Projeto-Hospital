package model;

public class ConsultaPresencial extends Consulta{

    private int sala;

    public ConsultaPresencial(int codigo, String data, double valor, int sala) {
        super(codigo, data, valor);
        this.sala = sala;
    }

    @Override
    public String detalhesConsulta() {
        return "Código da consulta: " + codigo + " | Data: " + data + " | Valor: " + valor;
    }

    @Override
    public double getValor() {
        return super.getValor();
    }

    @Override
    public int getCodigo() {
        return super.getCodigo();
    }

    @Override
    public String getData() {
        return super.getData();
    }

    @Override
    public void setCodigo(int codigo) {
        super.setCodigo(codigo);
    }

    @Override
    public void setData(String data) {
        super.setData(data);
    }

    @Override
    public void setValor(double valor) {
        super.setValor(valor);
    }

    @Override
    public void agendarConsulta() {

    }

    @Override
    public void finalizarConsulta() {

    }

    @Override
    public String toString() {
        return "";
    }

    public void setSala(int sala) {
        this.sala = sala;
    }
}
