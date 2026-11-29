package tp4.ex1;

public class ComplexFTPAdapter implements ISimpleFTP {

    private IComplexFTP adaptee;

    public ComplexFTPAdapter(IComplexFTP adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public void connectToServer() {
        adaptee.connect();
    }

    @Override
    public void sendSingleMessage(String message) {
        adaptee.sendMessages(new String[]{message});
    }
}
