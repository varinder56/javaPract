/*
**Q8:** Write a program using HttpURLConnection
 to connect to a valid HTTP URL and display the server's response code and headers on the console.
*/


import java.io.*;
import java.net.*;

public class HttpUrlConnectionExample {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.example.com");

            HttpURLConnection con =
                    (HttpURLConnection) url.openConnection();

            con.setRequestMethod("GET");
            con.connect();

            // Display response code
            System.out.println("Response Code: "
                    + con.getResponseCode());

            // Display response message
            System.out.println("Response Message: "
                    + con.getResponseMessage());

            // Display response headers
            System.out.println("\nResponse Headers:");

            for (int i = 1; ; i++) {
                String headerName = con.getHeaderFieldKey(i);
                String headerValue = con.getHeaderField(i);

                if (headerName == null && headerValue == null) {
                    break;
                }

                if (headerName != null) {
                    System.out.println(
                            headerName + ": " + headerValue);
                }
            }

            con.disconnect();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}