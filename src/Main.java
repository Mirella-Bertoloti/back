//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Carro carro = new Carro("BMW", "320i", Float.valueOf(354000));
    IO.println(carro);

    Carro carro1 = new Carro(Float.valueOf(354000), "BMW");
    IO.println(carro1);


    Moto moto = new Moto("Yamaha", "R15", Float.valueOf(24000));
    IO.println(moto);

    Moto moto1 = new Moto("R15", Float.valueOf(24000));
    IO.println(moto1);


    Caminhao caminhao = new Caminhao("Mercedes-Benz", "L 1690", Float.valueOf(290000));
    IO.println(caminhao);

    Caminhao caminhao1 = new Caminhao("Mercedes-Benz", Float.valueOf(290000));
    IO.println(caminhao1);


    Bicicleta bicicleta = new Bicicleta("GT Sprint", "Aro 20 BMX", Float.valueOf(500));
    IO.println(bicicleta);

    Bicicleta bicicleta1 = new Bicicleta("GT Sprint", "Aro 20 BMX");
    IO.println(bicicleta1);

}
