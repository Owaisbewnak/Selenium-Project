package SeleniumScenario1;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class VerifyLinkStatus {

	public static int invalidLinkCount;

	public static void VerifyLink(String Link) throws IOException {
		if (Link != null && !Link.isEmpty()) {
			try {
				URL url = new URL(Link);
				// Open HTTP Connection
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();

				// Set TimeOut
				connection.setConnectTimeout(300);

				// set request method to HEAD to check only the headers , not the entire content
				connection.setRequestMethod("HEAD");

				// Connect the URL
				connection.connect();

				if (connection.getResponseCode() == 200) {

				} else {
					System.out.println(Link + ":" + connection.getResponseMessage() + ":" + connection.HTTP_NOT_FOUND);
					invalidLinkCount++;
				}

			} catch (MalformedURLException e) {

				e.printStackTrace();
			}
		}
	}

	public static void getInvalidLinkCount() {
		System.out.println("Total Invalid Links : " + invalidLinkCount);
	}
}
