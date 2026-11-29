
package tp4.ex1;

public class Adapter implements ISimpleFTP, IComplexFTP {
    private IComplexFTP ftp;

    public Adapter(IComplexFTP ftp) {
        this.ftp = ftp;
    }
    
    public void sendSingleMessage(String msg){
        ftp.sendMessages(new String[] {msg});
    }

    public void connectToServer(){
        ftp.connect();
    }

    @Override
    public void connect() {
        ftp.connect();
    }

    @Override
    public void sendMessages(String[] messages) {
        ftp.sendMessages(messages);
    }

    @Override
    public String getDirectoryList() {
        return ftp.getDirectoryList();
    }
    
    
}
