public class Moto {
    public String marca;
    public String modelo;
    public Float preco;

    public Moto(String marca, String modelo, Float preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
    }

    public Moto(String modelo, Float preco) {
        this.modelo = modelo;
        this.preco = preco;
    }

    public String acelerar(){
        return "Acelerando";
    }
    public String empinar(){
        return "Empinando";
    }

    @Override
    public String toString() {
        return "Moto" +
                "\nmarca = " + marca +
                "\nmodelo = " + modelo +
                "\npreco = " + preco;
    }
}
