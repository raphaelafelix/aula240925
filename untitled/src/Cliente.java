import java.net.*;
import java.io.*;
//import com.google.gson.*;

public class Cliente {
    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 12345);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

        String msg;
        while (true) {
            System.out.print("Digite o JSON com os valores ou sair: ");
            msg = teclado.readLine(); // digita o json { chave-valor }
            out.println(msg); // enviar o json para o servidor

            String resposta = in.readLine(); // recebe a resposta do servidor
            System.out.println("Servidor: " + resposta); // mostra a resposta

            if (msg.equalsIgnoreCase("sair")) break;
        }

        socket.close();
    }
}