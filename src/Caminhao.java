public class Caminhao {
    public String marca;
    public String modelo;
    public Float preco;

    public Caminhao(String marca, String modelo, Float preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
    }

    public Caminhao(String marca, Float preco) {
        this.marca = marca;
        this.preco = preco;
    }

    public String acelerar(){
        return "Acelerando";
    }
    public String estacionar(){
        return "Estacionando";
    }

    @Override
    public String toString() {
        return "Caminhao" +
                "\nmarca='" + marca +
                "\nmodelo='" + modelo +
                "\npreco=" + preco;
    }
}
