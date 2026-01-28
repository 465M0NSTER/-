import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class base {

    private String login;
    private String password;
    private String uuid;


    public void readBase(String inputLogin, String inputPass) throws IOException {
        File file = new File("C:/Users/bdani/Desktop/JSON.txt");
        if(!file.exists()) file.createNewFile();
        Scanner sc = new Scanner(file);
        while (sc.hasNextLine()){
            String line = sc.nextLine();
            String[] str = line.split(";");
            String userLogin = find(str[0]);
            if(inputLogin.equals(userLogin)){
                this.login = userLogin;
                this.password = find(str[1]);
                this.uuid = find(str[2]);
            }
        }
    }
    public void writeBase(String inputLogin, String inputPass) throws IOException {
        File file = new File("C:/Users/bdani/Desktop/JSON.txt");
        if(!file.exists()) file.createNewFile();
        FileWriter writer = new FileWriter(file,true);

    }

    private static String find(String subStr){
        int startIndex = subStr.indexOf("{" + 1);
        int endIndex = subStr.indexOf("}");
        return subStr.substring(startIndex, endIndex);
    }
}
