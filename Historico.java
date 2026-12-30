

import java.time.LocalDateTime;
import java.util.ArrayList;

// Classe responsável pelo histórico
public class Historico {

    // Identificador do histórico
    private int idHistorico;

    // Descrição da operação realizada
    private String descricao;

    // Data e hora da operação
    private LocalDateTime dataHora;

    // Funcionário responsável pela operação
    private int idFuncionario;

    // Lista que guarda todos os históricos
    private static ArrayList<Historico> listaHistorico =
            new ArrayList<>();

    // Construtor da classe
    public Historico(int idHistorico, String descricao,
                     int idFuncionario) {

        this.idHistorico = idHistorico;

        this.descricao = descricao;

        this.idFuncionario = idFuncionario;

        // Registar automaticamente a data e hora
        this.dataHora = LocalDateTime.now();
    }

    // Método para adicionar um histórico
    public static void adicionarHistorico(Historico historico) {

        listaHistorico.add(historico);
    }

    // Método para consultar todos os históricos
    public static ArrayList<Historico> consultarHistorico() {

        return listaHistorico;
    }

    // Método para pesquisar histórico pelo ID
    public static Historico pesquisarHistorico(int id) {

        for (Historico historico : listaHistorico) {

            if (historico.idHistorico == id) {

                return historico;
            }
        }

        return null;
    }

    // Método para mostrar os dados do histórico
    public void mostrarHistorico() {

        System.out.println("ID: " + idHistorico);

        System.out.println("Descrição: " + descricao);

        System.out.println("Data e hora: " + dataHora);

        System.out.println("Funcionário: " + idFuncionario);

        System.out.println("-------------------------");
    }

    // Métodos para consultar os atributos
    public int getIdHistorico() {

        return idHistorico;
    }

    public String getDescricao() {

        return descricao;
    }

    public LocalDateTime getDataHora() {

        return dataHora;
    }

    public int getIdFuncionario() {

        return idFuncionario;
    }
}
