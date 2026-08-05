public class Carro {
    public String marca;
    public String modelo;
    public Float preco;

    public Carro(String marca, String modelo, Float preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
    }

    public Carro(Float preco, String marca) {
        this.preco = preco;
        this.marca = marca;
    }

    public String acelerar(){
        return "Acelerando";
    }
    public String frear(){
        return "Freando!";
    }

    @Override
    public String toString() {
        return "Carro" +
                "\nmarca = " + marca +
                "\nmodelo = " + modelo +
                "\npreco = " + preco;
    }
}
