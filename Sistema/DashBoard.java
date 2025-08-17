package Sistema;

import java.util.ArrayList;

public class DashBoard {

    private ArrayList<CadastroTarefas> tarefas;

    public DashBoard() {
        tarefas = new ArrayList<>();
    }

    public void adicionarTarefa(CadastroTarefas tarefa) {
        tarefas.add(tarefa);
    }

    public void mostrarTarefas() {
        System.out.println("Tarefas a fazer:");
        for (CadastroTarefas t : tarefas) {
            System.out.println("- " + t.getTitulo());
        }
    }

    public void mostrarStatus() {
        System.out.println("Status das tarefas:");
        for (CadastroTarefas t : tarefas) {
            System.out.println(t.getTitulo() + " -> " + (t.isStatus() ? "Concluída" : "Pendente"));
        }
    }
}
