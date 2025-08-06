package SeleniumConcept;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;

public class propertyFile {
	public static void main (String[]args) throws IOException {
		String path = "C:\\Users\\USER\\Downloads\\Keerthi = vasan.txt";
		
		FileWriter write = new FileWriter(path, true);
		write.write("\nKeerthi=Vasan");
		
		write.write("\nhk=bruce");
		
		FileReader read = new FileReader(path);
		
		Properties pro = new Properties ();
		pro.load(read);
		
		System.out.println(pro.getProperty("Keerthi"));
		
		System.out.print(pro.getProperty("hk"));
		
		write.write("\nhk=bruce");
		write.close();
		
	}
}
