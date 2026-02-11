package Pracscr;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

import org.testng.annotations.Test;


public class DeserTest {

	@Test
	public void desializeTest() throws IOException, ClassNotFoundException{
		
		FileInputStream fileout=new FileInputStream("./f.txt");
		ObjectInputStream obj=new ObjectInputStream(fileout);
		NFSGame user1obj=(NFSGame)obj.readObject();
		System.out.println(user1obj.name);
		System.out.println(user1obj.level);
		System.out.println(user1obj.score);
		System.out.println(user1obj.life);
		System.out.println("done");
	}
}
