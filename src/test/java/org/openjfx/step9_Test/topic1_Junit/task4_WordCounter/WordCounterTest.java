package org.openjfx.step9_Test.topic1_Junit.task4_WordCounter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.openjfx.step9_Test.topic1_Junit.task4_WordCounter.WordCounter.countWords;

public class WordCounterTest {
    @Test
    void sampleText(){
        Assertions.assertEquals(4, countWords("Slon jivotnoye bolshe kota"));
    }
    @Test
    void voidText(){
        Assertions.assertEquals(0, countWords(null));
    }
    @Test
    void manySpacesText(){
        Assertions.assertEquals(3, countWords("one  two   three"));
    }
    @Test
    void tabsAndLinesText() {
        Assertions.assertEquals(4, countWords("\tAga\nnovaya stroka\tzdesb"));
    }
}
