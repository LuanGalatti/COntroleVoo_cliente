
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class ClienteSocket {

    public String lerInformacaoPassagem() {
        String[] opcoes = {"Consultar", "Marcar"};
        String codigo = "";
        int conMar = JOptionPane.showOptionDialog(null, "O quer realizar? ", "consulta", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opcoes, null);
        if (conMar == 0) {
            codigo += "C;";
        } else {
            codigo += "M;";
        }
        codigo += JOptionPane.showInputDialog("Qual o codigo do voo?") + ";";
        codigo += JOptionPane.showInputDialog("Qual o seu assento?");

        return codigo;
    }

    public void comunicarComServidor() {
        try {
            Socket servidor = new Socket("localhost", 4444);//endereco e porta
            PrintWriter out = new PrintWriter(servidor.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(servidor.getInputStream()));
            String mensagem = lerInformacaoPassagem();
            out.println(mensagem);
            int resultado;
            while ((resultado = in.read()) != -1) {
                mostrarResultado(resultado);
            }
        } catch (IOException io) {
            System.err.println("Problemas de IO");
        }

    }

    public void mostrarResultado(int resposta) {
        switch (resposta) {
            case 0:
                JOptionPane.showMessageDialog(null, "Voo Disponivel");
                break;

            case 1:
                JOptionPane.showMessageDialog(null, "Assento indisponivel");
                break;

            case 2:
                JOptionPane.showMessageDialog(null, "Assento inexistente");
                break;

            case 3:
                JOptionPane.showMessageDialog(null, "Voo inexistente");
                break;
            case 4:
                JOptionPane.showMessageDialog(null, "Marcacao realizada");
                break;

        }
    }
}
