public class PacoteViagem {
    Transporte transporte;
    Hospedagem hospedagem;
    String destino;
    int dias;

    public PacoteViagem(Transporte transporte, Hospedagem hospedagem, String destino, int dias) {
        this.transporte = transporte;
        this.hospedagem = hospedagem;
        this.destino = destino;
        this.dias = dias;
    }

    // Total da hospedagem
    public double calcularHospedagem() {
        return dias * hospedagem.valorDiaria;
    }

    // Aplica margem de lucro
    public double calcularLucro(double valor, double margem) {
        return valor + (valor * margem / 100);
    }

    // Total do pacote
    public double calcularTotal(double margem, double taxas) {
        double total = transporte.valor + calcularHospedagem();
        total = calcularLucro(total, margem);
        return total + taxas;
    }
}