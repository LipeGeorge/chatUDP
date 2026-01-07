import java.net.InetAddress;
import java.net.UnknownHostException;

public class App{

    public static void main(String[] args) throws UnknownHostException {
        
        Receiver receiver = new Receiver( Integer.parseInt(args[0]) );
        Thread tReceiver = new Thread(receiver);
        
        Sender sender = new Sender(InetAddress.getByName("localhost"), Integer.parseInt(args[1]));
        Thread tSend = new Thread(sender);

        tReceiver.start();
        tSend.start();

    }
    
}
