package Sistema;

import java.util.ArrayList;

public class CadastroMetas {
    public String titulo;
    public String prazo;

    public CadastroMetas(String titulo, String prazo){
        this.titulo = titulo;
        this.prazo = prazo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPrazo() {
        return prazo;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }

    ArrayList<CadastroTarefas> TarefasRe = new ArrayList<>();

    public void setTarefasRe(ArrayList<CadastroTarefas> tarefasRe) {
        TarefasRe = tarefasRe;
    }

    public void ComparacaoTarefas(CadastroTarefas tarefa) {
        if (this.titulo != null && this.titulo.equals(tarefa.getTitulo())) {
            TarefasRe.add(tarefa);
        }
    }

    public ArrayList<CadastroTarefas> getTarefasRelacionadas() {
        return TarefasRe;
    }

    public double CalcularProgresso() {
        if (TarefasRe.isEmpty()) {
            return 0.0;
        }
        int finalizadas = 0;
        for (CadastroTarefas t : TarefasRe) {
            if (t.isfinalizada()) {
                finalizadas++;
            }

        }
        return (finalizadas * 100) / TarefasRe.size();

    }

    public ArrayList<CadastroTarefas> getTarefasRe() {
        return TarefasRe;
    }

    public void ValidacaoMeta() {
        if (CalcularProgresso() >= 100) {
            System.out.println("Parabéns! A meta '" + titulo + "' foi alcancaa.");
        } else {
            System.out.println("A meta '" + titulo + "'. Progresso atual: " + String.format("%.2f", CalcularProgresso()) + "%.");
        }
    }
}
