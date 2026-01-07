import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Receiver implements Runnable{
    
    @Override
    public void run(){
        
        int port = 9876;
        byte buffer[] = new byte[1024]; 

        try (DatagramSocket socket = new DatagramSocket(port)) {
            
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            while(true){
                socket.receive(packet);

            }

        } catch (SocketException se){
            se.printStackTrace();

        } catch (IOException e){
            e.printStackTrace();
        }

    }

}
