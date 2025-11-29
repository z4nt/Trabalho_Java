import java.util.Scanner;

public class ContatoProfissional extends Contato {
    private String empresa;
    private String cargo;

    public ContatoProfissional(String nome, String empresa, String cargo) {
        super(nome);
        this.empresa = empresa;
        this.cargo = cargo;
    }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public void editarEmpresa(Scanner sc) {
        System.out.print("Nova empresa (enter para manter): ");
        String novo = sc.nextLine();
        if (!novo.isEmpty()) empresa = novo;
    }

    public void editarCargo(Scanner sc) {
        System.out.print("Novo cargo (enter para manter): ");
        String novo = sc.nextLine();
        if (!novo.isEmpty()) cargo = novo;
    }
    @Override
    public void preencherTelefonesEmails(Scanner sc) {
        String continuar;

        do {
            System.out.print("Telefone comercial: ");
            String tel = sc.nextLine();
            adicionarTelefone(tel);

            System.out.print("Adicionar outro telefone comercial? (s/n): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("s"));

        do {
            System.out.print("Email corporativo: ");
            String email = sc.nextLine();
            adicionarEmail(email);

            System.out.print("Adicionar outro email corporativo? (s/n): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("s"));
    }
    @Override
    public String toString() {
        return super.toString() +
               "Empresa: " + empresa +
               "\nCargo: " + cargo + "\n";
    }
}
