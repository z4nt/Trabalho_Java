import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcao;

        do {
            System.out.println("\n=== AGENDA ===");
            System.out.println("1 - Adicionar Contato Pessoal");
            System.out.println("2 - Adicionar Contato Profissional");
            System.out.println("3 - Listar Contatos");
            System.out.println("4 - Buscar por Nome");
            System.out.println("5 - Buscar por Email");
            System.out.println("6 - Remover");
            System.out.println("7 - Editar");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nomeP = sc.nextLine();
                    System.out.print("Data de aniversário: ");
                    String data = sc.nextLine();
                    Endereco End = new Endereco();
                    ContatoPessoal cp = new ContatoPessoal(nomeP, data);
                    cp.preencherTelefonesEmails(sc);
                    cp.setEndereco(End.preencherEndereco(sc));
                    agenda.adicionarContato(cp);
                    break;

                case 2:
                    System.out.print("Nome: ");
                    String nomePro = sc.nextLine();
                    System.out.print("Empresa: ");
                    String emp = sc.nextLine();
                    System.out.print("Cargo: ");
                    String cargo = sc.nextLine();
                    Endereco End2 = new Endereco();
                    ContatoProfissional cpro = new ContatoProfissional(nomePro, emp, cargo);
                    cpro.preencherTelefonesEmails(sc);
                    cpro.setEndereco(End2.preencherEndereco(sc));
                    agenda.adicionarContato(cpro);
                    break;

                case 3:
                    agenda.listarTodos();
                    break;

                case 4:
                    System.out.print("Nome: ");
                    String nomeBusca = sc.nextLine();
                    Contato c = agenda.buscarPorNome(nomeBusca);
                    System.out.println(c != null ? c : "Não encontrado");
                    break;

                case 5:
                System.out.print("Digite o email para busca: ");
                String emailBusca = sc.nextLine();

                Contato encontrado = agenda.buscarPorEmail(emailBusca);

                if (encontrado != null) {
                    System.out.println("Contato encontrado:");
                    System.out.println(encontrado);
                 } else {
                    System.out.println("Nenhum contato com esse email.");
                }
                break;


                case 6:
                    System.out.print("Nome: ");
                    agenda.removerContato(sc.nextLine());
                    break;

                case 7:
                    System.out.print("Nome: ");
                    agenda.editarContato(sc.nextLine());
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}
