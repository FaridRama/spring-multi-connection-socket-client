package multi.connection.java.simplifield;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
    private Socket socket;
    private DataOutputStream out;
    private Scanner in;

    public Client() throws IOException {
        try {
            socket = new Socket("127.0.0.1", Server.PORT);
            out = new DataOutputStream(socket.getOutputStream());
            in = new Scanner(System.in);
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        writeMessages();
    }

    private void writeMessages() throws IOException {
        String line = "";
        while (!line.equals(Server.STOP_STRING)) {
            line = in.nextLine();
            out.writeUTF(line);
        }
        close();
    }

    private void close() throws IOException {
        socket.close();
        out.close();
        in.close();
    }

    public static void main(String[] args) throws IOException {
        new Client();
    }
}
