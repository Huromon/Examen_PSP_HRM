package Ejercicio3;

import jdk.swing.interop.SwingInterOpUtils;

import java.io.*;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class AgendaCliente {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(InetAddress.getLoopbackAddress(), 5150), 3000);
            socket.setSoTimeout(5000);
            try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                 PrintWriter salida = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
                 Scanner teclado = new Scanner(System.in)) {
                System.out.println(entrada.readLine());
                while (true) {
                    System.out.print("> ");
                    if (!teclado.hasNextLine()) break;
                    String comando = teclado.nextLine();
                    salida.println(comando);
                    String respuesta = entrada.readLine();
                    if (respuesta == null) break;
                    System.out.println(respuesta);
                    if (comando.equalsIgnoreCase("EXIT")){
                        System.out.println("desconectado del servidor");
                        break;}
                }
            }
        }
    }
}
