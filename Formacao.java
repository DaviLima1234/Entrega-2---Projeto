public class Formacao {

    private String instituicao;
    private String curso;
    private int anoConclusao;

    public Formacao(String instituicao, String curso, int anoConclusao) {
        this.instituicao = instituicao;
        this.curso = curso;
        this.anoConclusao = anoConclusao;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getAnoConclusao() {
        return anoConclusao;
    }

    public void setAnoConclusao(int anoConclusao) {
        this.anoConclusao = anoConclusao;
    }

    @Override
    public String toString() {
        return "Instituição: " + instituicao +
                "\nCurso: " + curso +
                "\nAno de Conclusão: " + anoConclusao;
    }
}