/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package swimming1;

/**
 *
 * @author Contributor
 */
import java.io.*;
import java.util.*;
public class Swimming1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        Scanner myFile = new Scanner (new File ("swimming.txt"));
        String [] swimmer = new String [53];
        String [] event = new String [26];
        String temp = "";
        int countswimmer = 0;
        int countevent = 0;
        
        while (myFile.hasNextLine()) {
            temp = myFile.nextLine();
            System.out.println(temp);
            if (temp.isEmpty()) {
                continue;
            }
            if (Character.isDigit(temp.charAt(0))) {
                swimmer[countswimmer] = temp;
                System.out.println("swimmer array " + countswimmer + " " + swimmer[countswimmer]);
                countswimmer++;
            } else {
                event[countevent] = temp;
                System.out.println("event array " + countevent + " " + event[countevent]);
                countevent++;
            }
        }
        myFile.close();
    }
}
