package exception;

import java.io.FileReader;
import java.io.PrintWriter;

public class App6_trywithResourse {

	public static void main(String[] args) throws Exception {

		try (FileReader fr = new FileReader("abc.txt")) {
			// file will close automatically
		}

		FileReader fr = new FileReader("abc.txt");
		PrintWriter pw = new PrintWriter("op.txt");
		try (fr; pw) {
			// multiple resources are allowed, seprated by ;
			// object reference fr and pw are final.
		}

	}

}
