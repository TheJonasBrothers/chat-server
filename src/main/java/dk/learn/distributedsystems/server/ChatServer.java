package dk.learn.distributedsystems.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {

    private final int port;

    public ChatServer(int port) {
        this.port = port;
    }


    public void start() {

        try(ServerSocket serverSocket = new ServerSocket(port)){
            getSocket(serverSocket);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void getSocket(ServerSocket serverSocket) {
        try(Socket socket = serverSocket.accept()){
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(),true);

            while(true){

                String line = input.readLine();
                System.out.println("Server received: " + line);
                if(line.equals("stop")){
                    break;
                }
                output.println("Echo from server: "+ line);

            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
