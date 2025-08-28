class Veiculo {
    String marca;
    String modelo;

    Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    String descricao() {
        return "Marca: " + marca + ", Modelo: " + modelo;
    }
}

class Carro extends Veiculo {
    int portas;

    Carro(String marca, String modelo, int portas) {
        super(marca, modelo);
        this.portas = portas;
    }

    @Override
    String descricao() {
        return super.descricao() + ", Portas: " + portas;
    }
}

class Caminhao extends Veiculo {
    double capacidadeTon;

    Caminhao(String marca, String modelo, double capacidadeTon) {
        super(marca, modelo);
        this.capacidadeTon = capacidadeTon;
    }

    @Override
    String descricao() {
        return super.descricao() + ", Capacidade (Ton): " + capacidadeTon;
    }
}