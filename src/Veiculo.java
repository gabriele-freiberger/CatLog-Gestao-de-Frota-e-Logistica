public abstract class Veiculo {
    //attributes
    private String placa;
    private String modelo;
    private double capCargaMax;
    private double quilometragem;
    private double custoPorKM;

    public Veiculo(String placa, String modelo, double capCargaMax, double quilometragem, double custoPorKM) { //constructor
        this.placa = placa;
        this.modelo = modelo;
        this.capCargaMax = capCargaMax;
        this.quilometragem = quilometragem;
        this.custoPorKM = custoPorKM;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getCapCargaMax() {
        return capCargaMax;
    }

    public void setCapCargaMax(double capCargaMax) {
        this.capCargaMax = capCargaMax;
    }

    public double getQuilometragem() {
        return quilometragem;
    }

    public void setQuilometragem(double quilometragem) {
        this.quilometragem = quilometragem;
    }

    public double getCustoPorKM() {
        return custoPorKM;
    }

    public void setCustoPorKM(double custoPorKM) {
        this.custoPorKM = custoPorKM;
    }

    public abstract double calcularCustoViagem (double distancia);
}

