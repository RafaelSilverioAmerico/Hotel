import java.util.*;

public class Hotel {

    private ArrayList<Quarto> quartos = new ArrayList<>();

    public void cadastrarQuarto(Quarto quarto) {

        if (buscarQuarto(quarto.getNumero()) != null) {
            System.out.println("Já existe um quarto com esse número.");
            return;
        }

        quartos.add(quarto);
    }

    public void listarQuartos() {

        for (Quarto quarto : quartos) {

            System.out.println(quarto);
        }
    }

    public Quarto buscarQuarto(int numeroQuarto) {

        for (Quarto quarto : quartos) {
            if (quarto.getNumero() == numeroQuarto) {
                return quarto;
            }
        }
        return null;
    }

    public void removerQuarto(int numeroQuarto) {

        for (Quarto quarto : quartos) {
            if (quarto.getNumero() == numeroQuarto) {
                quartos.remove(quarto);
                System.out.println("Quarto removido com sucesso!");
                return;
            }
        }
        System.out.println("Quarto não encontrado!");
    }

    public void listarQuartosDisponiveis() {

        for (Quarto quarto : quartos) {
            if (!quarto.isOcupado()) {
                System.out.println(quarto);
            }
        }
    }
}
