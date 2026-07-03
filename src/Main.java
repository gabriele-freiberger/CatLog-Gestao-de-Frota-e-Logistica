public class Main {
    public static void main(String[] args) {

        GerenciadorFrota gerenciador = new GerenciadorFrota();

        Caminhao c1 = new Caminhao(
            "ABC-1234",
            "Volvo",
            20000,
            45000,
            10,
            6
        );

        Caminhao c2 = new Caminhao(
            "DEF-5678",
            "Volvo",
            25000,
            52000,
            8,
            4
        );


        Van v1 = new Van(
            "GHI-9123",
            "Renault",
            20000,
            40000,
            4,
            true
        );


        Van v2 = new Van(
            "JKL-4567",
            "Renault",
            22000,
            43000,
            5,
            false
        );

        gerenciador.adicionarVeiculo(c1);
        gerenciador.adicionarVeiculo(c2);
        gerenciador.adicionarVeiculo(v1);
        gerenciador.adicionarVeiculo(v2);

        gerenciador.exibirRelatorioViagem(150);

        gerenciador.rodarRevisaoGeral();
    }
}
