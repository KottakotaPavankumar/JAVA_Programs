package DCCN;

import java.net.*; 
import java.io.*; 
 
class NewServer 
{ 
 public static void main(String[] args) throws Exception
 
 { 
  ServerSocket ss = new ServerSocket(6500); 
  Socket s = ss.accept(); 
  DataInputStream dis = new DataInputStream(s.getInputStream()); 
  DataOutputStream dos = new DataOutputStream(s.getOutputStream()); 
  String stream=""; 
  String input="";
  
  for(int i=1; i<=4; i++) 
	  
  {
	  
   stream = dis.readUTF(); 
   System.out.println("Request " + i + ": " + stream); 
   dos.writeUTF("Hello"); 
   dos.flush(); 
   Thread.currentThread();
   Thread.sleep(1000); 
   
  }
  
  dis.close();
  dos.close(); 
  s.close(); 
  ss.close(); 
 }
 
}