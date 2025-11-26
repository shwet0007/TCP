import java.io.*;
import java.net.*;

public class FTServer {
    public static void main(String[] args) {
        int port = 6000;
        String saveDir = "/Users/shwet/Downloads/ok"; // Save incoming file here

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started. Waiting for file...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected: " + socket.getInetAddress());

            DataInputStream dis = new DataInputStream(socket.getInputStream());

            // Receive file name
            String fileName = dis.readUTF();
            System.out.println("Receiving file: " + fileName);

            FileOutputStream fos = new FileOutputStream(saveDir + fileName);

            // Receive file data
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = dis.read(buffer)) > 0) {
                fos.write(buffer, 0, bytesRead);
            }

            fos.close();
            dis.close();
            socket.close();

            System.out.println("File received and saved to ServerFiles/" + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
