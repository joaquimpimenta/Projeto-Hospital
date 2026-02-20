package model;

public class PagamentoPix implements Pagamento{

    @Override
    public void processarPagamento(double valor) {
        System.out.println("========================");
        System.out.println("Escaneando QRCODE");
        System.out.println("Pagamento realizado com sucesso! -R$" + valor );
        System.out.println("========================");
    }
}
