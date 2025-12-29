package strings;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class StringProcessorTest {

    @Test
    void printCopiedString_Zero_n_ReturnsRepeatedString(){
        StringProcessor sp = new StringProcessor();
        assertEquals("", sp.printCopiedString("Ab",0));
    }

    @Test
    void printCopiedString_Positive_n_ReturnsRepeatedString(){
        StringProcessor sp = new StringProcessor();
        assertEquals("AbAbAb", sp.printCopiedString("Ab",3));
        assertEquals("aaaa", sp.printCopiedString("aa",2));
    }

    @Test
    void printCopiedString_Negative_n_ThrowsIllegalArgumentException(){
        StringProcessor sp = new StringProcessor();
        assertThrows(IllegalArgumentException.class, () -> sp.printCopiedString("Ab", -3));
    }

    @Test
    void printCopiedString_EmptyString_ReturnsEmptyString(){
        StringProcessor sp = new StringProcessor();
        assertEquals("", sp.printCopiedString("",3));
    }

    @Test
    void countOccurrences_test1(){
        StringProcessor sp = new StringProcessor();
        assertEquals(3, sp.countOccurrences("abababa", "aba"));
        assertEquals(2, sp.countOccurrences("aaa", "aa"));
    }

    @Test
    void countOccurrences_test2(){
        StringProcessor sp = new StringProcessor();
        assertThrows(IllegalArgumentException.class, () -> sp.countOccurrences("abababa", ""));
    }

    @Test
    void countOccurrences_test3(){
        StringProcessor sp = new StringProcessor();
        assertThrows(IllegalArgumentException.class, () -> sp.countOccurrences("abababa", null));
    }

    @Test
    void countOccurrences_test4(){
        StringProcessor sp = new StringProcessor();
        assertEquals(0, sp.countOccurrences("abababa", "c"));
    }

    @Test
    void countOccurrences_test5(){
        StringProcessor sp = new StringProcessor();
        assertEquals(0, sp.countOccurrences("", "c"));
    }

    @Test
    void countOccurrences_test6(){
        StringProcessor sp = new StringProcessor();
        assertEquals(0, sp.countOccurrences("ab", "abc"));
    }

    @Test
    void convertDigitsToWords_test1(){
        StringProcessor sp = new StringProcessor();
        assertEquals("одиндватри", sp.convertDigitsToWords("123"));
    }

    @Test
    void convertDigitsToWords_test2(){
        StringProcessor sp = new StringProcessor();
        assertEquals("AодинBдваCодинD", sp.convertDigitsToWords("A1B2C1D"));
    }

    @Test
    void convertDigitsToWords_test3(){
        StringProcessor sp = new StringProcessor();
        assertEquals("ABC", sp.convertDigitsToWords("ABC"));
    }

    @Test
    void convertDigitsToWords_test4(){
        StringProcessor sp = new StringProcessor();
        assertEquals("", sp.convertDigitsToWords(""));
    }

    @Test
    void convertDigitsToWords_test5(){
        StringProcessor sp = new StringProcessor();
        assertEquals("456!@#", sp.convertDigitsToWords("456!@#"));
    }

    @Test
    void removeEverySecondChar_test1(){
        StringProcessor sp = new StringProcessor();
        StringBuilder sb = new StringBuilder("abcdef");  // abcdef
        sp.removeEverySecondChar(sb);
        assertEquals("ace", sb.toString());
    }

    @Test
    void removeEverySecondChar_test2(){
        StringProcessor sp = new StringProcessor();
        StringBuilder sb = new StringBuilder();
        sp.removeEverySecondChar(sb);
        assertEquals("", sb.toString());
    }

    @Test
    void removeEverySecondChar_test3(){
        StringProcessor sp = new StringProcessor();
        StringBuilder sb = new StringBuilder("w");
        sp.removeEverySecondChar(sb);
        assertEquals("w", sb.toString());
    }

    @Test
    void removeEverySecondChar_test4(){
        StringProcessor sp = new StringProcessor();
        StringBuilder sb = new StringBuilder("mw");
        sp.removeEverySecondChar(sb);
        assertEquals("m", sb.toString());
    }

    @Test
    void reverseWordsPreservingSpaces_test1(){
        StringProcessor sp = new StringProcessor();
        assertEquals("dd c b    aaa", sp.reverseWordsPreservingSpaces("aaa b c    dd"));
    }

    @Test
    void reverseWordsPreservingSpaces_test2(){
        StringProcessor sp = new StringProcessor();
        assertEquals("bb  a", sp.reverseWordsPreservingSpaces("a  bb"));
    }

    @Test
    void reverseWordsPreservingSpaces_test3(){
        StringProcessor sp = new StringProcessor();
        assertEquals("123", sp.reverseWordsPreservingSpaces("123"));
    }

    @Test
    void reverseWordsPreservingSpaces_test4(){

        StringProcessor sp = new StringProcessor();
        assertEquals("", sp.reverseWordsPreservingSpaces(""));
    }

    @Test
    void replaceHexLiteralsWithDecimals_test1(){
            StringProcessor sp = new StringProcessor();
            assertEquals("Васе 16 лет", sp.replaceHexLiteralsWithDecimals("Васе 0x00000010 лет"));
        }

    @Test
    void replaceHexLiteralsWithDecimals_test2() {
        StringProcessor sp = new StringProcessor();
        assertEquals("  10     11    ", sp.replaceHexLiteralsWithDecimals("  0x0000000A     0x0000000B    "));
    }

    @Test
    void replaceHexLiteralsWithDecimals_test3() {
        StringProcessor sp = new StringProcessor();
        assertEquals("Просто текст", sp.replaceHexLiteralsWithDecimals("Просто текст"));
    }

    @Test
    void replaceHexLiteralsWithDecimals_test4() {
        StringProcessor sp = new StringProcessor();
        assertEquals("", sp.replaceHexLiteralsWithDecimals(""));
    }

    @Test
    void replaceHexLiteralsWithDecimals_test5() {
        StringProcessor sp = new StringProcessor();
        assertNull(sp.replaceHexLiteralsWithDecimals(null));
    }
}
