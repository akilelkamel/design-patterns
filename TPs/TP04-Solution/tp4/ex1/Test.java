/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp4.ex1;

/**
 *
 * @author hp
 */
public class Test {
    public static void main(String[] args) {
        IComplexFTP ftp = new ComplexFTP();
        
        ISimpleFTP sftp = new Adapter(ftp);
        
        sftp.connectToServer();
        sftp.sendSingleMessage("Hello");
        
        IComplexFTP cftp = new Adapter(ftp);
        
    }
 
}
