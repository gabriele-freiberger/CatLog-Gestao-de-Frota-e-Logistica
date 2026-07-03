public class Van extends Veiculo{
    private boolean isolamentoTermico;

    public Van(String placa, String modelo, double capCargaMax, double quilometragem, double custoPorKM, boolean isolamentoTermico) {
        super(placa, modelo, capCargaMax, quilometragem, custoPorKM);
        this.isolamentoTermico = isolamentoTermico;
    }

    public boolean isIsolamentoTermico() {
        return isolamentoTermico;
    }

    public void setIsolamentoTermico(boolean isolamentoTermico) {
        this.isolamentoTermico = isolamentoTermico;
    }

    @Override
    public double calcularCustoViagem(double distancia) {
        double custo = distancia * getCustoPorKM();
        if (isolamentoTermico) {
            custo += 45;
        }
        return custo;
    }
}
