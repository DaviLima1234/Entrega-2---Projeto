import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== CRIADOR DE CURRÍCULOS =====");

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Digite seu email: ");
        String email = scanner.nextLine();

        System.out.print("Digite seu telefone: ");
        String telefone = scanner.nextLine();

        Usuario usuario = new Usuario(nome, idade, email, telefone);

        Curriculo curriculo = new Curriculo(usuario);

        int opcao;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Adicionar experiência");
            System.out.println("2 - Adicionar formação");
            System.out.println("3 - Adicionar habilidade");
            System.out.println("4 - Exibir currículo");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Empresa: ");
                    String empresa = scanner.nextLine();

                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = scanner.nextLine();

                    System.out.print("Tempo de serviço: ");
                    int tempo = scanner.nextInt();
                    scanner.nextLine();

                    Experiencia experiencia = new Experiencia(empresa, cargo, descricao, tempo);

                    curriculo.adicionarExperiencia(experiencia);

                    System.out.println("Experiência adicionada com sucesso!");
                    break;

                case 2:

                    System.out.print("Instituição: ");
                    String instituicao = scanner.nextLine();

                    System.out.print("Curso: ");
                    String curso = scanner.nextLine();

                    System.out.print("Ano de conclusão: ");
                    int ano = scanner.nextInt();
                    scanner.nextLine();

                    Formacao formacao = new Formacao(instituicao, curso, ano);

                    curriculo.adicionarFormacao(formacao);

                    System.out.println("Formação adicionada com sucesso!");
                    break;

                case 3:

                    System.out.print("Habilidade: ");
                    String habilidadeNome = scanner.nextLine();

                    System.out.print("Nível: ");
                    String nivel = scanner.nextLine();

                    Habilidade habilidade = new Habilidade(habilidadeNome, nivel);

                    curriculo.adicionarHabilidade(habilidade);

                    System.out.println("Habilidade adicionada com sucesso!");
                    break;

                case 4:

                    curriculo.exibirCurriculo();
                    break;

                case 0:

                    System.out.println("Encerrando sistema...");
                    break;

                default:

                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}