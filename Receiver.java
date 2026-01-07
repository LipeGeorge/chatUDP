import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Receiver implements Runnable{
    
    private int port;

    public Receiver(int port){
        this.port = port;

    }

    @Override
    public void run(){
        
        byte buffer[] = new byte[1024]; 

        try (DatagramSocket socket = new DatagramSocket(this.port)) {
            
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            
            String msg;
            while(true){
                
                socket.receive(packet);
                msg = new String(packet.getData(), 0, packet.getLength());

                System.out.println(msg);

            }

        } catch (SocketException se){
            se.printStackTrace();

        } catch (IOException e){
            e.printStackTrace();
        }

    }

}
