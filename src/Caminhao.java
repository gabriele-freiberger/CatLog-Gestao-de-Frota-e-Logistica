public class Caminhao extends Veiculo implements Manutenivel {
    private int quantEixos;

    public Caminhao(String placa, String modelo, double capCargaMax, double quilometragem, double custoPorKM, int quantEixos) {
        super(placa, modelo, capCargaMax, quilometragem, custoPorKM);
        this.quantEixos = quantEixos;
    }

    public int getQuantEixos() {
        return quantEixos;
    }

    public void setQuantEixos(int quantEixos) {
        this.quantEixos = quantEixos;
    }

    @Override
    public double calcularCustoViagem(double distancia) {
        return (distancia * getCustoPorKM()) + (10 * quantEixos);
    }

    @Override
    public void verificarManutencao() {
        if (getQuilometragem() > 50000) {
            System.out.println("Caminhao " + getPlaca() + " precisa de manutencao!");
        } else {
            System.out.println("Caminhao " + getPlaca() + " nao precisa de manutencao.");
        }
    }
}
