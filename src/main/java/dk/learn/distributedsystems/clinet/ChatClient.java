package dk.learn.distributedsystems.clinet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    private final String host;
    private final int port;

    public ChatClient(String host, int port) {
        this.host = host;
        this.port = port;
    }


    public void startClient() {
        try(Socket socket = new Socket(host, port)){
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);
            String requestString;
            String responseString;

            do{
                requestString = scanner.nextLine();
                output.println(requestString);
                if(!requestString.equals("stop")){
                    responseString = input.readLine();
                    System.out.println(responseString);
                }
            }while(!requestString.equals("stop"));

        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("Client closed");
        }
    }
}
