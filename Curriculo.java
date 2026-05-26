import java.util.ArrayList;

public class Curriculo {

    private Usuario usuario;
    private ArrayList<Experiencia> experiencias;
    private ArrayList<Formacao> formacoes;
    private ArrayList<Habilidade> habilidades;

    public Curriculo(Usuario usuario) {

        this.usuario = usuario;
        this.experiencias = new ArrayList<>();
        this.formacoes = new ArrayList<>();
        this.habilidades = new ArrayList<>();
    }

    public void adicionarExperiencia(Experiencia experiencia) {

        experiencias.add(experiencia);
    }

    public void adicionarFormacao(Formacao formacao) {

        formacoes.add(formacao);
    }

    public void adicionarHabilidade(Habilidade habilidade) {

        habilidades.add(habilidade);
    }

    public void exibirCurriculo() {

        System.out.println("\n===== CURRÍCULO =====");

        System.out.println(usuario);

        System.out.println("\n--- EXPERIÊNCIAS ---");

        for (Experiencia experiencia : experiencias) {

            System.out.println(experiencia);
            System.out.println();
        }

        System.out.println("--- FORMAÇÕES ---");

        for (Formacao formacao : formacoes) {

            System.out.println(formacao);
            System.out.println();
        }

        System.out.println("--- HABILIDADES ---");

        for (Habilidade habilidade : habilidades) {

            System.out.println(habilidade);
            System.out.println();
        }
    }
}