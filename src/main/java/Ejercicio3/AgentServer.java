package Ejercicio3;

import org.w3c.dom.ls.LSOutput;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AgentServer {

    static void main() throws IOException {
        AgentServer agentServer = new AgentServer(5150);
        agentServer.iniciar();

    }
    private final ServerSocket servidor;
    private HashMap<String,Contacto> listaContactos ;

    private final ExecutorService clientes = Executors.newCachedThreadPool();
    private volatile boolean activo = true;
    public AgentServer(int puerto) throws IOException {
        this.servidor = new ServerSocket();
        this.servidor.bind(new InetSocketAddress(InetAddress.getLoopbackAddress(), puerto));
        listaContactos= new HashMap<>();
        Contacto c1 = new Contacto("Hugo" , "88443945");
        Contacto c2 = new Contacto("Juan" , "61249723");
        Contacto c3 = new Contacto("Pedro" , "10989455");
        Contacto c4 = new Contacto("Ana" , "768853323");


        listaContactos.put(c1.getNombre(), c1);
        listaContactos.put(c2.getNombre(), c2);
        listaContactos.put(c3.getNombre(), c3);
        listaContactos.put(c4.getNombre(), c4);

    }
    public void iniciar() throws IOException {
        System.out.println("TCP escuchando en " + servidor.getLocalPort());
        while (activo) {
            try {
                Socket socket = servidor.accept(); // Bloquea hasta recibir cliente.
                clientes.submit(() -> atender(socket)); // Un hilo por conexión.
            } catch (SocketException e) {
                if (activo) throw e;
            }
        }
    }
    private void atender(Socket socket) {
        try (socket;
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {
            socket.setSoTimeout(30000);
            salida.println("Conectado. Comandos[ADD <nombre> <telefono> | SEARCH <NOMBRE> | LIST | EXIT ]");
            String linea;
            while ((linea = entrada.readLine()) != null) {
               String[] comando = linea.split(" ");
            switch (comando[0]){
                case "ADD" : {
                   if(comando.length==3){
                       try{
                           Integer.parseInt(comando[2]);
                           if (comando[2].length()!=9){
                               throw new IllegalArgumentException("Numero de telefono no valido");
                           }
                           Contacto cont = new Contacto(comando[1],comando[2]);
                           if (listaContactos.containsKey(comando[1])){
                               listaContactos.replace(comando[1],cont);
                           }else{
                               listaContactos.put(comando[1],cont);
                           }
                           salida.println("OK_GUARDADO");
                       }catch (NumberFormatException e ){
                           salida.println("Numero de telefono no valido");
                       }catch (IllegalArgumentException e ){
                           salida.println(e.getMessage());
                       }
                   }
                    break;
                } case "SEARCH" :{
                    if (comando.length == 2){
                        if(listaContactos.containsKey(comando[1])){
                                salida.println(listaContactos.get(comando[1]));
                        }else{
                            salida.println("NO_ENCONTRADO");
                        }
                    }else{
                        salida.println("comando erroneo");
                    }
                    break;
                } case "LIST" :{
                    if(listaContactos.isEmpty()){
                        salida.println("AGENDA_VACIA");
                    }else{
                        salida.println(listaContactos.values().stream().toList());
                    }

                    break;
                }
                case "EXIT": {
                    salida.println("desconectado del servidor");
                    socket.close();
                    break;
                }
                default:{
                    salida.println("No Se Ha Introducido Ningun Comando Valido");
                }
            }
            }
        } catch (IOException e) { System.out.println("Cliente desconectado: " + e.getMessage()); }
    }



}
