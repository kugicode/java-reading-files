/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filereadexample;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
/**
 *
 * @author anzoh
 */
public class FileReadExample {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String path = "mytextfile.txt";
        String line;
        
        try
            (BufferedReader br = new BufferedReader(new FileReader(path)))
        {
          while((line = br.readLine()) !=null){
          System.out.println(line);
          }
                }
        catch(IOException e){
            System.out.println(e);
        }
        
        
        
    }
    
}
