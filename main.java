public class main {
public static void main(String[] args) {
        Veiculo carro = new Carro("Toyota", "Corolla", 4);
        Veiculo caminhao = new Caminhao("Volvo", "FH", 18.0);

        System.out.println(carro.descricao());
        System.out.println(caminhao.descricao());
    }
}