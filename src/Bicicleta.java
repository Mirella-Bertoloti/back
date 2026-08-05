public class Bicicleta {
    public String marca;
    public String modelo;
    public Float preco;

    public Bicicleta(String marca, String modelo, Float preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
    }

    public Bicicleta(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String acelerar(){
        return "Acelerando";
    }
    public String virar(){
        return "Virando";
    }

    @Override
    public String toString() {
        return "Bicicleta" +
                "\nmarca = " + marca +
                "\nmodelo = " + modelo +
                "\npreco = " + preco;
    }
}
