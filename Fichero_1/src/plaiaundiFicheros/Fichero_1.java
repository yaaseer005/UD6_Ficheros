package plaiaundiFicheros;
import java.io.*;
public class Fichero_1 {

	public static void main(String[] args) throws IOException {
		File archivo = new File("correos.txt");

		BufferedReader lector = new BufferedReader(new FileReader(archivo));
		String linea;

		while ((linea = lector.readLine()) != null) {
			System.out.println(linea);
		}

		lector.close();
		}
		
	}


