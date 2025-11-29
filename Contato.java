import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Contato {
    private String nome;
    private List<String> telefones = new ArrayList<>();
    private List<String> emails = new ArrayList<>();
    private Endereco endereco;

    public Contato(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void adicionarTelefone(String telefone) {
        telefones.add(telefone);
    }

    public void adicionarEmail(String email) {
        emails.add(email);
    }

    public void editarNome(Scanner sc) {
        System.out.print("Novo nome (enter para manter): ");
        String novo = sc.nextLine();
        if (!novo.isEmpty()) setNome(novo);
    }
    public void preencherTelefonesEmails(Scanner sc) {
        // versão padrão (pode até ficar vazia ou genérica)
        String continuar;

        do {
            System.out.print("Telefone: ");
            String tel = sc.nextLine();
            adicionarTelefone(tel);

            System.out.print("Adicionar outro telefone? (s/n): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("s"));

        do {
            System.out.print("Email: ");
            String email = sc.nextLine();
            adicionarEmail(email);

            System.out.print("Adicionar outro email? (s/n): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("s"));
    }

    public List<String> getTelefones() {
        return telefones;
    }

    public List<String> getEmails() {
        return emails;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "\nTelefones: " + telefones +
                "\nEmails: " + emails +
                "\nEndereço: " + (endereco != null ? endereco : "Nenhum") +
                "\n";
    }
}
