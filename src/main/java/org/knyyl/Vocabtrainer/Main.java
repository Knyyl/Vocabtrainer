package org.knyyl.Vocabtrainer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Main {

    List<String> VocabOwnLangList = new List<>();
    List<String> VocabOtherLangList = new List<>();


    public void addVocab(String own, String other){
        VocabOtherLangList.append(other.toLowerCase());
        VocabOwnLangList.append(own.toLowerCase());
        VocabOwnLangList.toFirst();
        VocabOtherLangList.toFirst();
    }
    public int listLenghtCounter(){
        VocabOtherLangList.toFirst();
        int counter = 0;
        while(VocabOtherLangList.hasAccess()){
            VocabOtherLangList.next();
            counter++;
        }
        VocabOtherLangList.toFirst();
        return counter;
    }

    public static void main(String[] args) throws IOException {
        Main main = new Main();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            System.out.println("Enter opperation: ");
            String input = br.readLine();

            if (input.equals("add")) {

                System.out.println("Enter vocab own language");
                String own = br.readLine();

                System.out.println("Enter vocab other language");
                String other = br.readLine();

                main.addVocab(own, other);
            }

            if (input.equals("get")) {
                main.VocabOtherLangList.toFirst();
                main.VocabOwnLangList.toFirst();
                int lenght = main.listLenghtCounter();

                for (int i = 0; i < lenght; i++) {
                    String OtherLangString = main.VocabOtherLangList.getContent().toLowerCase();
                    String OwnLangString = main.VocabOwnLangList.getContent().toLowerCase();

                    System.out.println("Enter this vocab in own language " + OtherLangString);
                    input = br.readLine().toLowerCase();

                    if (input.equals(OwnLangString)) {
                        System.out.println("Good job, that was correct");
                    } else {
                        System.out.println("Sadly, it was incorrect, " + OwnLangString + " would have been correct");
                    }

                    main.VocabOwnLangList.next();
                    main.VocabOtherLangList.next();
                }
            }

        }
    }
}
