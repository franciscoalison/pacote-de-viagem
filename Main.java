import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // TRANSPORTE
        try (Scanner sc = new Scanner(System.in)) {
            // TRANSPORTE
            System.out.print("Tipo de transporte: ");
            String tipo = sc.nextLine();
            
            System.out.print("Valor do transporte (USD): ");
            double valorTransporte = sc.nextDouble();
            sc.nextLine();
            
            Transporte transporte = new Transporte(tipo, valorTransporte);
            
            // HOSPEDAGEM
            System.out.print("Descrição da hospedagem: ");
            String descricao = sc.nextLine();
            
            System.out.print("Valor da diária (USD): ");
            double valorDiaria = sc.nextDouble();
            
            Hospedagem hospedagem = new Hospedagem(descricao, valorDiaria);
            
            // PACOTE
            sc.nextLine();
            System.out.print("Destino: ");
            String destino = sc.nextLine();
            
            System.out.print("Quantidade de dias: ");
            int dias = sc.nextInt();
            
            PacoteViagem pacote = new PacoteViagem(transporte, hospedagem, destino, dias);
            
            // MARGEM E TAXAS
            System.out.print("Margem de lucro (%): ");
            double margem = sc.nextDouble();
            
            System.out.print("Taxas adicionais (USD): ");
            double taxas = sc.nextDouble();
            
            // VENDA
            sc.nextLine();
            System.out.print("Nome do cliente: ");
            String cliente = sc.nextLine();
            
            System.out.print("Forma de pagamento: ");
            String pagamento = sc.nextLine();
            
            Venda venda = new Venda(cliente, pagamento, pacote);
            
            // COTAÇÃO
            System.out.print("Cotação do dólar: ");
            double cotacao = sc.nextDouble();
            
            // RESULTADO
            venda.mostrarVenda(margem, taxas, cotacao);
        }
    }
}