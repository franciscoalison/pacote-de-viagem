public class Venda {
    String cliente;
    String formaPagamento;
    PacoteViagem pacote;

    public Venda(String cliente, String formaPagamento, PacoteViagem pacote) {
        this.cliente = cliente;
        this.formaPagamento = formaPagamento;
        this.pacote = pacote;
    }

    // Converter dólar para real
    public double converterParaReal(double valorDolar, double cotacao) {
        return valorDolar * cotacao;
    }

    public void mostrarVenda(double margem, double taxas, double cotacao) {
        double totalDolar = pacote.calcularTotal(margem, taxas);
        double totalReal = converterParaReal(totalDolar, cotacao);

        System.out.println("\n--- DADOS DA VENDA ---");
        System.out.println("Cliente: " + cliente);
        System.out.println("Forma de pagamento: " + formaPagamento);
        System.out.println("Destino: " + pacote.destino);
        System.out.println("Total em dólar: $" + totalDolar);
        System.out.println("Total em reais: R$ " + totalReal);
    }
}