package Pracscr;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import org.testng.annotations.Test;



  class NFSGame implements Serializable
{
	  String name;
	 int level;
     long score;
	  int life;
	
	public NFSGame() {}
	
	public NFSGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public long getScore() {
		return score;
	}

	public void setScore(long score) {
		this.score = score;
	}

	public int getLife() {
		return life;
	}

	public void setLife(int life) {
		this.life = life;
	}
	
	
	
}
   public class Runnerc {
     @Test 
     public void serializationTestt() throws IOException{
	NFSGame user1obj=new NFSGame("sonali",10,5000,2);
	
	//this file we created to store the java to binary converted data in form of text
	FileOutputStream fileout=new FileOutputStream("./f.txt");
	//it is used to achieve the serialization
	ObjectOutputStream objout=new ObjectOutputStream(fileout);
	//to write the java code into binary format
	objout.writeObject(user1obj);
	System.out.println("===done===");
}


	
}
