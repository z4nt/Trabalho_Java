import java.util.Scanner;

public class ContatoPessoal extends Contato {
    private String dataAniversario;

    public ContatoPessoal(String nome, String dataAniversario) {
        super(nome);
        this.dataAniversario = dataAniversario;
    }

    public String getDataAniversario() {
        return dataAniversario;
    }

    public void setDataAniversario(String dataAniversario) {
        this.dataAniversario = dataAniversario;
    }

    public void editarDataAniversario(Scanner sc) {
        System.out.print("Nova data de aniversário (enter para manter): ");
        String novo = sc.nextLine();
        if (!novo.isEmpty()) dataAniversario = novo;
    }

    @Override
    public void preencherTelefonesEmails(Scanner sc) {
        String continuar;

        do {
            System.out.print("Telefone pessoal: ");
            String tel = sc.nextLine();
            adicionarTelefone(tel);

            System.out.print("Adicionar outro telefone pessoal? (s/n): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("s"));

        do {
            System.out.print("Email pessoal: ");
            String email = sc.nextLine();
            adicionarEmail(email);

            System.out.print("Adicionar outro email pessoal? (s/n): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("s"));
    };

    @Override
    public String toString() {
        return super.toString() + "Aniversário: " + dataAniversario + "\n";
    }
}
