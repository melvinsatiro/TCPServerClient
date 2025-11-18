import java.io.*;
import java.net.*;


class TCPClient {
    public static void main(String[] args) throws Exception {
        String sentence;
        String modifieldSentence;
        BufferedReader inFromUswe = new BufferedReader(new InputStreamReader(System.in));
        Socket clientSocket = new Socket("localhost", 6789);
        DataOutputStream outputServer = new DataOutputStream(clientSocket.getOutputStream());
        BufferedReader inFromServer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        sentence = inFromUswe.readLine();
        outputServer.writeBytes(sentence + '\n');
        modifieldSentence = inFromServer.readLine();
        System.out.println("FROM SERVER:" + modifieldSentence);
        clientSocket.close();


    }


}
