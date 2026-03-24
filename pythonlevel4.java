/*
 * Name: Reggie Daniel
 * Date: 9/29/25 🙁
 * Description: Automatic HTTP get-request parse system that searches for anything that isn't a normal character or a period, adds them up and if there is valid text keeps searching.
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class pythonlevel4 {

     public static void ParseLink(String line) throws IOException {
          String NumberData = "";
         for (int i = 0; i < line.length(); i++) {
          String textItem = String.valueOf(line.charAt(i));

          if (textItem.toUpperCase().equals(textItem.toLowerCase()) && !textItem.equals(" ")) {
             NumberData += textItem;
          }
         }

         if (!(NumberData.equals(""))) {
            URL newURL = new URL("http://www.pythonchallenge.com/pc/def/linkedlist.php?nothing="+NumberData);
            BufferedReader reader = new BufferedReader(new InputStreamReader(newURL.openStream()));
            String newLine = reader.readLine();
            System.out.println(newLine);

            boolean hasNumber= false;

            for (int i = 0; i < newLine.length(); i++) {
               String textValue = String.valueOf(newLine.charAt(i));

               if (textValue.toUpperCase().equals(textValue.toLowerCase()) && !(textValue.equals(" ")) && !textValue.equals(".")) {
                    hasNumber = true;
                    break;
               }
            }

            if (hasNumber) {
               ParseLink(newLine);
            }
         }
     }

     public static void main(String[] args) throws IOException {
         String NumberData = "";
         String baseURL = "http://www.pythonchallenge.com/pc/def/linkedlist.php?nothing=1";
         URL url = new URL("http://www.pythonchallenge.com/pc/def/linkedlist.php?nothing=12345");
         BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));
         String line = reader.readLine();
         System.out.println(line);

         ParseLink(line);
     }
}
 