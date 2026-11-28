public class Veiculo {
    private int codigo;
    private String modelo;
    private int ano;
    private double valorReais;
    private double cotacaoDolar;
    private double valorDolares;
    
    public Veiculo(int codigo, String modelo, int ano, double valorReais, double cotacaoDolar, double valorDolares) {
        this.codigo = codigo;
        this.modelo = modelo;
        this.ano = ano;
        this.valorReais = valorReais;
        this.cotacaoDolar = cotacaoDolar;
        this.valorDolares = valorDolares;
    }

    // getters e setters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getValorReais() {
        return valorReais;
    }

    public void setValorReais(double valorReais) {
        this.valorReais = valorReais;
    }

    public double getCotacaoDolar() {
        return cotacaoDolar;
    }

    public void setCotacaoDolar(double cotacaoDolar) {
        this.cotacaoDolar = cotacaoDolar;
    }

    public double getValorDolares() {
        return valorDolares;
    }

    public void setValorDolares(double valorDolares) {
        this.valorDolares = valorDolares;
    }
}