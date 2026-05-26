public class Habilidade {

    private String nomeHabilidade;
    private String nivel;

    public Habilidade(String nomeHabilidade, String nivel) {
        this.nomeHabilidade = nomeHabilidade;
        this.nivel = nivel;
    }

    public String getNomeHabilidade() {
        return nomeHabilidade;
    }

    public void setNomeHabilidade(String nomeHabilidade) {
        this.nomeHabilidade = nomeHabilidade;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    @Override
    public String toString() {
        return "Habilidade: " + nomeHabilidade +
                "\nNível: " + nivel;
    }
}