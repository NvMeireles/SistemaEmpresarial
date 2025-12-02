import java.util.ArrayList;

public class empresa {

    private ArrayList<funcionario> funcionarios = new ArrayList<>();

    public void adicionarFuncionario(funcionario f){
        funcionarios.add(f);
    }

    public void listarFuncionarios(){
        for(funcionario f : funcionarios){
            System.out.println(f.getNome() + " - " + f.getCargo());
        }
    }

    public void comecarTrabalho(){
        for(funcionario f : funcionarios){
            f.executarTarefa();
        }
    }

}
