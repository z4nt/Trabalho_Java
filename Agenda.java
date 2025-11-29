import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Agenda {
    private List<Contato> contatos = new ArrayList<>();

    public void adicionarContato(Contato contato) {
        contatos.add(contato);
    }

    public void removerContato(String nome) {
        contatos.removeIf(c -> c.getNome().equalsIgnoreCase(nome));
    }

    public Contato buscarPorNome(String nome) {
        for (Contato c : contatos) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    public Contato buscarPorEmail(String email) {
        for (Contato c : contatos) {
        for (String e : c.getEmails()) {
            if (e.equalsIgnoreCase(email)) {
                return c;
            }
        }
    }
        return null;
    }

    public void listarTodos() {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        for (Contato c : contatos) {
            System.out.println(c);
        }
    }

    // public void editarContato(String nome) {
    //     Contato c = buscarPorNome(nome);
    //     if (c == null) {
    //         System.out.println("Contato não encontrado.");
    //         return;
    //     }

    //     c.setNome(c.getNome() + " (editado)");
    // }

    public void editarContato(String nome) {
        Contato c = buscarPorNome(nome);
        if (c == null) {
            System.out.println("Contato não encontrado.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        int opc;

        do {
            System.out.println("\n=== EDITANDO " + c.getNome() + " ===");

            System.out.println("1 - Editar nome");

            // opções específicas do tipo
            if (c instanceof ContatoPessoal) {
                System.out.println("2 - Editar data de aniversário");
            }

            if (c instanceof ContatoProfissional) {
                System.out.println("2 - Editar empresa");
                System.out.println("3 - Editar cargo");
            }

            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opc = Integer.parseInt(sc.nextLine());

            switch (opc) {
                case 1 -> c.editarNome(sc);

                case 2 -> {
                    if (c instanceof ContatoPessoal cp) {
                        cp.editarDataAniversario(sc);
                    } 
                    else if (c instanceof ContatoProfissional cp) {
                        cp.editarEmpresa(sc);
                    }
                }

                case 3 -> {
                    if (c instanceof ContatoProfissional cp) {
                        cp.editarCargo(sc);
                    }
                }
            }

        } while (opc != 0);

        System.out.println("Edição finalizada!");
    }
}
