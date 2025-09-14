package org.openjfx.step9_Test.topic1_Junit.task4_WordCounter;

public class WordCounter {
    public static int countWords(String text) {//нет обработки null, добавлю
        if(text == null || text.trim().isEmpty()){
            return 0;
        }
        return text.trim().split("\\s+").length;//тута получается по одному пробелу делим, исправил на //s+
    }
}
