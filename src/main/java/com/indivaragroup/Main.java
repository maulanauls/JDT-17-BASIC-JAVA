package com.indivaragroup;

import com.indivaragroup.house.floor.dto.CeramicDTO;
import com.indivaragroup.movie.logic.PlayListEveryYear;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String helloWorld = "HELLO, JDT-17";

        System.out.println("INI STRING UTK HELLO - WORLD =" +helloWorld);

        int helloInteger = 25;

        System.out.println("INI STRING UTK HELLO - INTEGER =" +helloInteger);

        double helloDouble = 25.5;

        System.out.println("INI STRING UTK HELLO - DOUBLE =" +helloDouble);

        boolean helloBoolean = true;

        System.out.println("INI STRING UTK HELLO - BOOLEAN=" +helloBoolean);


        char helloChar = 'A';

        System.out.println("INI STRING UTK HELLO - CHAR "+ helloChar);

        // 1. house floor / keramik
        // 2. registrations personal id
        // 3. scoring students
        // 4. narrowing / casting data number
        // 5. primitive data
        // 6. type data array
        // 7. favorite list video AV


        // 8. To do activity

        PlayListEveryYear playListEveryYear = new PlayListEveryYear();

        playListEveryYear.getFavoritePlayList();


    }
}