import model.Aluguel;
import model.Cliente;
import model.Filme;

public class Main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Aila", "35998670994");
        System.out.println(c1.getNome());
        System.out.println(c1.getTelefone());

        Filme f1 = new Filme("O verao que mudou minha vida", "Romance");
        System.out.println(f1.getGenero());
        System.out.println(f1.getTitulo());

        Aluguel a1 = new Aluguel(c1,f1, 40);
        System.out.println("dias: "+ a1.getDias());
        System.out.println("total "+ a1.valor());
    }
}