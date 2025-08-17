package Sistema;

public class CadastroTarefas {
    public String titulo;
    public String descricao;
    public boolean status;

    public CadastroTarefas(String titulo, String descricao, boolean status) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = status;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isStatus() {
        return status;
    }

    public boolean getStatus(){
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public boolean isfinalizada() {
        return this.status;
    }

}