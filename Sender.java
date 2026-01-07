import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Scanner;

public class Sender implements Runnable{
    
    private InetAddress ip;
    private int port;

    String msg;

    Scanner input = new Scanner(System.in);

    public Sender(InetAddress add, int port){

        ip = add;
        this.port = port;

    }

    public void run(){ 

        try(DatagramSocket socket = new DatagramSocket()){

            byte[] bytes = new byte[1024];
            DatagramPacket packet;

            while (true) {
                
                msg = input.nextLine(); // ler o teclado

                bytes = msg.getBytes(); // converte a mensagem para bytes

                packet = new DatagramPacket(bytes, bytes.length); // cria o pacote

                // configura
                packet.setAddress(this.ip);
                packet.setPort(this.port);

                // envia
                socket.send(packet);

            }

        } catch(SocketException se){
            se.printStackTrace();
        
        } catch(IOException e){
            e.printStackTrace();
        }

    }

}
