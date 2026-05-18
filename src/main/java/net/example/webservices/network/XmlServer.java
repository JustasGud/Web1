package net.example.webservices.network;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Simple server that sends XML data over localhost.
 */
public class XmlServer {

    private final int port;

    /**
     * @param port server port
     */
    public XmlServer(int port) {
        this.port = port;
    }

    /**
     * Starts the server and sends XML to a single client.
     *
     * @param xml XML text to send
     */
    public void sendXml(String xml) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started on port " + port + ". Waiting for client...");
            try (Socket socket = serverSocket.accept();
                 BufferedWriter writer = new BufferedWriter(
                         new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8))) {
                writer.write(xml);
                writer.flush();
                System.out.println("XML sent to client.");
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Server failed to send XML.", exception);
        }
    }
}
