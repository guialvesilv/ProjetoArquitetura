public class Main {
    public static void main(String[] args) {
        ProcessadorPagamento processador = new ProcessadorPagamento();

        Pagamento cartao = new CartaoCredito();
        Pagamento pix = new Pix();
        Pagamento boleto = new Boleto();

        processador.processarPagamento(cartao);
        processador.processarPagamento(pix);
        processador.processarPagamento(boleto);
    }
}