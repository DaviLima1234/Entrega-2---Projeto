public class Experiencia {

    private String empresa;
    private String cargo;
    private String descricao;
    private int tempoServico;

    public Experiencia(String empresa, String cargo, String descricao, int tempoServico) {
        this.empresa = empresa;
        this.cargo = cargo;
        this.descricao = descricao;
        this.tempoServico = tempoServico;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getTempoServico() {
        return tempoServico;
    }

    public void setTempoServico(int tempoServico) {
        this.tempoServico = tempoServico;
    }

    @Override
    public String toString() {
        return "Empresa: " + empresa +
                "\nCargo: " + cargo +
                "\nDescrição: " + descricao +
                "\nTempo de Serviço: " + tempoServico + " anos";
    }
}