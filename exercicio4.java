import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

class Contatinho {
    String nome;
    String email;
    String telefone;
    String categoria;

    public Contatinho(String nome, String email, String telefone, String categoria) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.categoria = categoria;
    }

    public String formatar() {
        return nome + "#" + email + "#" + telefone + "#" + categoria;
    }

class Agenda {
    ArrayList<Contatinho> lista = new ArrayList<>();

    public void addContatinho(Contatinho c) {
        lista.add(c);
    }
    public void ordenarLista() {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = i + 1; j < lista.size(); j++) {
                if (lista.get(i).nome.compareTo(lista.get(j).nome) > 0) {
                    Contatinho temp = lista.get(i);
                    lista.set(i, lista.get(j));
                    lista.set(j, temp);
                }
            }
        }
    }
    public void salvarLista() {
        try {
            FileWriter fw = new FileWriter("contatinhos.txt");

            for (Contatinho c : lista) {
                fw.write(c.formatar() + "\n");
            }

            fw.close();
            System.out.println("arquivo salvo!");
        } catch (IOException e) {
            System.out.println("erro ao salvar");
        }
    }
}
public class Exercicio04 {
    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        Contatinho c1 = new Contatinho("Jonatas da Silva", "jonatas@gmail.com", "83999999", "Amigos");
        Contatinho c2 = new Contatinho("Joao Roberto", "joaoroberto@gmail.com", "83888888", "Amigos");
        Contatinho c3 = new Contatinho("Edilane Franca", "edilane@gmail.com", "83777777", "Amigos");
        Contatinho c4 = new Contatinho("Felipe Barbosa", "felipe@gmail.com", "83666666", "Amigos");
        Contatinho c5 = new Contatinho("Mairon Rutra", "mairon@gmail.com", "83555555", "Amigos");
        Contatinho c6 = new Contatinho("Thomas Henrique", "thomas@gmail.com", "83444444", "Amigos");

        agenda.addContatinho(c1);
        agenda.addContatinho(c2);
        agenda.addContatinho(c3);
        agenda.addContatinho(c4);
        agenda.addContatinho(c5);
        agenda.addContatinho(c6);
        agenda.ordenarLista();
        agenda.salvarLista();
    }
}