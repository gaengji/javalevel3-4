package exception.ex0;

public class NetworkServiceV0 {

    public void sendMessage(String data) {
        String address = "https://example.com";
        NetWorkClientV0 client = new NetWorkClientV0(address);
        client.connect();
        client.send(data);
        client.disconnect();;

    }
}
