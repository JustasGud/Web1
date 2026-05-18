package net.example.webservices.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Simple client that receives XML data over localhost.
 */
public class XmlClient {

    /**
     * Receives XML from a server.
     *
     * @param host server host
     * @param port server port
     * @return received XML text
     */
    public String receiveXml(String host, int port) {
        try (Socket socket = new Socket(host, port);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {
            StringBuilder builder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line).append(System.lineSeparator());
            }
            return builder.toString().trim();
        } catch (IOException exception) {
            throw new IllegalStateException("Client failed to receive XML.", exception);
        }
    }
}
