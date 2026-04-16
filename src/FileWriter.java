import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import static java.nio.file.StandardOpenOption.*;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author wulft
 *
 * Demonstrates how to use Java NIO, a thread safe File IO library
 * to write a text file
 */
public class FileWriter {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // Test data the lines of the file we will write
        ArrayList<String> recs = new ArrayList<>();
        boolean done = true;
        String fName;
        String lName;
        String ID;
        String email;
        String YOB;
        do {
            fName = SafeInput.getNonZeroLenString(in, "Enter your first name");
            lName = SafeInput.getNonZeroLenString(in, "Enter your last name");
            System.out.println("Name: " + fName + " " + lName);
            ID = SafeInput.getRegExString(in, "Enter your six digit ID", "^[0-9]{6}$");
            System.out.println("ID: " + ID);
            email = SafeInput.getRegExString(in, "Enter your email", "^(.+)@(.+)$");
            System.out.println("Your email is: " + email);
             YOB = SafeInput.getRegExString(in, "Enter your year of birth", "^[0-9]{4}$");
            System.out.println("Your year of birth is: " + YOB);
            String csvRec = fName+", "+lName+", "+ID+", "+email+", "+YOB;
            recs.add(csvRec);
            done = SafeInput.getYNConfirm(in, "Do you want to add another person's data?");

        }while(done);
        String fileName = SafeInput.getNonZeroLenString(in,"Enter the file name");

            File workingDirectory = new File(System.getProperty("user.dir"));
            Path file = Paths.get(workingDirectory.getPath() + "\\src\\"+fileName+".csv");

            try
            {
                // Typical java pattern of inherited classes
                // we wrap a BufferedWriter around a lower level BufferedOutputStream
                OutputStream out =
                        new BufferedOutputStream(Files.newOutputStream(file, CREATE));
                BufferedWriter writer =
                        new BufferedWriter(new OutputStreamWriter(out));

                // Finally can write the file LOL!

                for(String rec : recs)
                {
                    writer.write(rec, 0, rec.length());  // stupid syntax for write rec
                    // 0 is where to start (1st char) the write
                    // rec. length() is how many chars to write (all)
                    writer.newLine();  // adds the new line

                }
                writer.close(); // must close the file to seal it and flush buffer
                System.out.println("Data file written!");
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }

        }

    }