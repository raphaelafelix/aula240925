import java.net.*;
import java.io.*;

public class Servidor {
    public static void main(String[] args) throws Exception {
        ServerSocket servidor = new ServerSocket(12345);
        System.out.println("Servidor esperando...");

        Socket socket = servidor.accept(); // aceitando requisições
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true); // escrever dados

        String msg;
        while ((msg = in.readLine()) != null) { // enquanto tiver mensagem, executo-as
            System.out.println("Cliente: " + msg);


            if(msg.contains("\"acao\":\"divisao\"")){

                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim(); // 10 2
                // substitui tudo que não é numero. já o trim guarda apenas o requisitado na determinada variável

                // separar em partes
                String[] partes; // uso colchetes para guardar mais de um valor na string
                partes = numeros.split("\\s+"); // separa os numeros pelo espaço
                int a, b;
                a = Integer.parseInt(partes [0]); // converte de string pra numero (int)
                b = Integer.parseInt(partes [1]);

                double total = a/b;
                out.println("Resultado: " + total); // resposta simples

            }
            else if(msg.contains("\"acao\":\"quadrado\"")){ // para calcular o n elevado ao quadrado
                String numero;
                numero = msg.replaceAll("[^0-9]", " ").trim();
                String[] partes;
                partes = numero.split("\\s+");
                int n;
                n = Integer.parseInt(partes [0]);

                double total =  n*n;
                out.println("Resultado: " + total); // resposta simples
            }

            else if(msg.contains("\"acao\":\"ola\"")){ // mostrar o nome digitado
                String name;
                name = msg.replaceAll("[^a-zA-Z]", " ").trim();
                String partes[];
                partes = name.split("\\s+");
                String nome;
                nome = partes[3];

                out.println("Olá " + nome + "! Seja bem-vindo(a)");
            }

            else if(msg.contains("\"acao\":\"dobro\"")){ // para calcular o dobro
                String numero;
                numero = msg.replaceAll("[^0-9]", " ").trim();
                String[] partes;
                partes = numero.split("\\s+");
                int n;
                n = Integer.parseInt(partes [0]);

                double total =  n*2;
                out.println("Resultado: " + total); // resposta simples
            }
            else if(msg.contains("\"acao\":\"subtracao\"")) { //para subtrair

                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();

                // separar em partes
                String[] partes; // uso colchetes para guardar mais de um valor na string
                partes = numeros.split("\\s+"); // separa os numeros pelo espaço
                int a, b;
                a = Integer.parseInt(partes[0]); // converte de string pra numero (int)
                b = Integer.parseInt(partes[1]);

                double total = a - b;
                out.println("Resultado: " + total); // resposta simples
            }
            else if(msg.contains("\"acao\":\"resto\"")) { //para mostrar o resto da divisao

                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();

                // separar em partes
                String[] partes; // uso colchetes para guardar mais de um valor na string
                partes = numeros.split("\\s+"); // separa os numeros pelo espaço
                int a, b;
                a = Integer.parseInt(partes[0]); // converte de string pra numero (int)
                b = Integer.parseInt(partes[1]);

                double total = a%b;
                out.println("Resultado: " + total); // resposta simples
            }
            else if(msg.contains("\"acao\":\"maiuscula\"")){ // retorna em letra maiuscula
                String letras;
                letras = msg.replaceAll("[^a-zA-Z]", " ").trim();
                String[] partes;
                partes = letras.split("\\s+");
                String frase;
                frase = partes[3];
                String oracao;
                oracao = frase.toUpperCase();
                out.println(oracao);
            }
            else if(msg.contains("\"acao\":\"minuscula\"")){ // retorna em letra minuscula
                String letras;
                letras = msg.replaceAll("[^a-zA-Z]", " ").trim();
                String[] partes;
                partes = letras.split("\\s+");
                String frase;
                frase = partes[3];
                String oracao;
                oracao = frase.toLowerCase();
                out.println(oracao);
            }
            else if(msg.contains("\"acao\":\"inverter\"")) { // inverte a palavra
                String letras;
                letras = msg.replaceAll("[^a-zA-Z]", " ").trim();
                String[] partes;
                partes = letras.split("\\s+");
                String palavra;
                palavra = partes[3];
                palavra = new StringBuilder(palavra).reverse().toString();
                out.println(palavra);
            }
            else if(msg.contains("\"acao\":\"boasvindas\"")){ // mostrar dados como idade e nome
                String name;
                name = msg.replaceAll("[^a-zA-Z]", " ").trim();
                String partes[];
                partes = name.split("\\s+");
                String nome;
                nome = partes[3];

                String numero;
                numero = msg.replaceAll("[^0-9]", " ").trim();
                String[] parte;
                parte = numero.split("\\s+");
                int idade;
                idade = Integer.parseInt(parte [0]);


                out.println("Bem-vindo(a), " + nome + " você tem " + idade + " anos!!!");
            }

            if (msg.equalsIgnoreCase("sair")) break;
        }

        socket.close();
        servidor.close();
    }
}