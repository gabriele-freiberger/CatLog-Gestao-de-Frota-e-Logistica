import java.util.ArrayList;
import java.util.List;

public class GerenciadorFrota {

    private List<Veiculo> frota;

    public GerenciadorFrota() {
        frota = new ArrayList<>();
    }

    public void adicionarVeiculo(Veiculo v) {
        frota.add(v);
    }

    public void exibirRelatorioViagem(double distancia) {
        System.out.println("\nRelatorio de Viagem:");
        for (Veiculo v : frota) {
            System.out.println("Placa: " + v.getPlaca());
            System.out.println("Modelo: " + v.getModelo());

            double custo = v.calcularCustoViagem(distancia);

            System.out.println("Custo da viagem: R$ " + custo);
            System.out.println("----------------------------");
        }
    }

    public void rodarRevisaoGeral() {
        System.out.println("\nRevisao Geral");

        for (Veiculo v : frota) {
            if (v instanceof Manutenivel) {
                Manutenivel m = (Manutenivel) v;
                m.verificarManutencao();
            }

        }

    }
}