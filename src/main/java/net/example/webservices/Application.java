package net.example.webservices;

import net.example.webservices.model.Student;
import net.example.webservices.network.XmlClient;
import net.example.webservices.network.XmlServer;
import net.example.webservices.transform.JaxbStudentTransformer;
import net.example.webservices.transform.XmlTransformer;
import net.example.webservices.util.SampleDataFactory;

/**
 * Runs the task scenario:
 * 1. Creates a POJO.
 * 2. Transforms it to XML and prints it.
 * 3. Sends XML over the network.
 * 4. Receives XML on the client side.
 * 5. Validates and transforms XML back to POJO.
 * 6. Prints the POJO to the console.
 */
public class Application {

    private static final int PORT = 5050;

    /**
     * Main entry point.
     *
     * @param args command-line arguments
     * @throws InterruptedException if thread sleep is interrupted
     */
    public static void main(String[] args) throws InterruptedException {
        XmlTransformer transformer = new JaxbStudentTransformer();
        Student student = SampleDataFactory.createStudent();

        String xml = transformer.transformToXML(student);
        System.out.println("POJO transformed to XML:\n");
        System.out.println(xml);

        XmlServer server = new XmlServer(PORT);
        Thread serverThread = new Thread(() -> server.sendXml(xml));
        serverThread.start();

        Thread.sleep(500L);

        XmlClient client = new XmlClient();
        String receivedXml = client.receiveXml("localhost", PORT);
        System.out.println("\nReceived XML from server:\n");
        System.out.println(receivedXml);

        Student receivedStudent = transformer.transformToPOJO(receivedXml);
        System.out.println("\nXML transformed back to POJO:\n");
        System.out.println(receivedStudent);

        serverThread.join();
    }
}
