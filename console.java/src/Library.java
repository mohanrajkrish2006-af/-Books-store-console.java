import java.io.*;
import java.util.*;

class Library {

    private final String FILE_NAME = "books.txt";

    void addBook(app b) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(b.toString() + "\n");
            System.out.println("Book Added Successfully");
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }

    
    void viewBooks() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("ID | NAME | ISSUED");
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                System.out.println(d[0] + " | " + d[1] + " | " + d[2]);
            }
        } catch (IOException e) {
            System.out.println("No Books Found");
        }
    }

    
    void searchBook(int id) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (Integer.parseInt(d[0]) == id) {
                    System.out.println("Book Found: " + d[1]);
                    return;
                }
            }
            System.out.println("Book Not Found");
        } catch (IOException e) {
            System.out.println("Error Reading File");
        }
    }


    void issueBook(int id) {
        List<String> list = new ArrayList<>();
        boolean issued = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (Integer.parseInt(d[0]) == id && d[2].equals("false")) {
                    list.add(d[0] + "," + d[1] + ",true");
                    issued = true;
                } else {
                    list.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Read Error");
        }

        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (String s : list) {
                fw.write(s + "\n");
            }
        } catch (IOException e) {
            System.out.println("Write Error");
        }

        if (issued)
            System.out.println("Book Issued Successfully");
        else
            System.out.println("Book Not Available");
    }
}

