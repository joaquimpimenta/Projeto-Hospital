package model;

public class PagamentoCartao implements Pagamento{

    @Override
    public void processarPagamento(double valor) {
        System.out.println("Aproximando cartão...");
        System.out.println("Realizando pagamento com sucesso. - R$" + valor);
        System.out.println("Pagamento realizado com sucesso!");
    }
}
