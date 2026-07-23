import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Hotel hotels = new Hotel();
        int opcao = 0;

        while (opcao != 8) {

            System.out.println(" ========== HOTEL ========== ");
            System.out.println("");
            System.out.println(" 1 - Cadastrar quarto ");
            System.out.println(" 2 - Listar quartos ");
            System.out.println(" 3 - Buscar quarto ");
            System.out.println(" 4 - Reservar quarto ");
            System.out.println(" 5 - Liberar quarto ");
            System.out.println(" 6 - Listar quartos disponíveis ");
            System.out.println(" 7 - Remover quarto ");
            System.out.println(" 8 - Sair ");
            System.out.println("");
            System.out.println(" ========== HOTEL ========== ");
            System.out.println("");
            System.out.print(" Escolha uma opcao: ");
            opcao = scan.nextInt();

            switch (opcao) {

                case 1:

                    scan.nextLine();
                    System.out.print(" Numero do quarto:");
                    int numero = scan.nextInt();

                    scan.nextLine();
                    System.out.print(" Tipo do quarto: ");
                    String tipo = scan.nextLine();

                    System.out.print(" Diaria do quarto: ");
                    double diaria = scan.nextDouble();

                    Quarto quarto = new Quarto(numero, tipo, diaria);
                    hotels.cadastrarQuarto(quarto);
                    System.out.print("Quarto cadastrado com sucesso!");
                    break;

                case 2:

                    hotels.listarQuartos();
                    break;

                case 3:

                    System.out.print(" Digite o numero do quarto: ");
                    int numeroQuarto = scan.nextInt();

                    Quarto quartoEncontrado = hotels.buscarQuarto(numeroQuarto);
                    if (quartoEncontrado != null) {
                        System.out.println(quartoEncontrado);
                    } else {
                        System.out.println(" Nenhum quarto encontrado");
                    }
                    break;

                case 4:

                    scan.nextLine();
                    System.out.print(" Numero do quarto: ");
                    int reservaQuarto = scan.nextInt();

                    Quarto reservaQuartos = hotels.buscarQuarto(reservaQuarto);

                    if (reservaQuartos != null) {
                        if (!reservaQuartos.isOcupado()) {
                            reservaQuartos.reservaQuarto();
                            System.out.println("Quarto reservado com sucesso!");
                        } else {
                            System.out.println(" Quarto ja esta reservado!");
                        }
                    } else {
                        System.out.println(" Nenhum quarto encontrado");
                    }
                    break;

                case 5:

                    scan.nextLine();
                    System.out.println(" Numero do quarto: ");
                    int liberar = scan.nextInt();

                    Quarto liberado = hotels.buscarQuarto(liberar);

                    if (liberado != null) {
                        if (liberado.isOcupado()) {
                            liberado.liberarQuarto();
                            System.out.println("Quarto liberado com sucesso!");
                        } else {
                            System.out.println("O Quarto ja esta liberado!");
                        }
                    }
                    else {
                        System.out.println("Nenhum quarto encontrado");
                    }
                    break;

                case 6:

                    hotels.listarQuartosDisponiveis();
                    break;

                case 7:

                    scan.nextLine();
                    System.out.println(" Digite o numero do quarto para remover: ");
                    int removerQuarto = scan.nextInt();

                    hotels.removerQuarto(removerQuarto);
                    break;

                case 8:

                    System.out.println(" Saindo do aplicativo.....");
                    break;

                default:

                    System.out.println(" Opção escolhida invalida!");
                    break;
            }
        }
        scan.close();
    }
}