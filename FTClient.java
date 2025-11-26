import java.io.*;
import java.net.*;

public class FTClient {
    public static void main(String[] args) {
        String serverIP = "127.0.0.1"; // localhost
        int port = 6000;
        String filePath = "/Users/shwet/Downloads/file/sample.txt"; // File to send

        try (Socket socket = new Socket(serverIP, port)) {
            File file = new File(filePath);
            FileInputStream fis = new FileInputStream(file);
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            // Send file name first
            dos.writeUTF(file.getName());

            // Send file data
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) > 0) {
                dos.write(buffer, 0, bytesRead);
            }

            fis.close();
            dos.close();
            socket.close();

            System.out.println("File sent successfully from ClientFiles/" + file.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
