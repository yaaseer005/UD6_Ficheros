import java.io.*;
import java.util.Scanner;
public class Fichero_2 {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		BufferedWriter escritor = new BufferedWriter(new FileWriter("correos.txt"));
		String[] campos = {"fecha", "hora", "para", "de", "asunto", "contenido"};

		System.out.print("Número de correos a registrar: ");
		int numCorreos = sc.nextInt();
		sc.nextLine();

		for (int i = 0; i < numCorreos; i++) {
			for (String campo : campos) {
				System.out.print(campo + ": ");
				escritor.write(campo + ":" + sc.nextLine());
				escritor.newLine();
			}
			escritor.write("******************");
			escritor.newLine();
		}

		escritor.close();
		sc.close();
		}
	}
