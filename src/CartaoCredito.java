public class CartaoCredito implements Pagamento {

    @Override
    public void processar() {
        System.out.println("Processando pagamento com Cartão de Crédito.");
    }
}