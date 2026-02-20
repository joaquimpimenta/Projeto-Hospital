package model;

public class PagamentoDinheiro implements Pagamento{

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Pagamento feito. ");
        System.out.println("R$" + valor);
    }
}
