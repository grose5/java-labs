package strings;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringProcessor {
    public String printCopiedString(String string, int n) {
        if(string == null) throw new IllegalArgumentException("string mustn`t be null");
        if (n < 0) {
            throw new IllegalArgumentException("N must be non-negative");
        }
        else if (n == 0) {
            return "";
        }

        StringBuilder str = new StringBuilder();
        for(int i = 0; i < n; i++){
            str.append(string);
        }
        return str.toString();
    }

    public int countOccurrences(String str1, String str2){
        if(str2 == null || str2.isEmpty()) throw new IllegalArgumentException("str2 must not be null or empty");
        int count = 0; // abababa aba
        int index = 0;
        while((index = str1.indexOf(str2, index)) != -1){
            count++;
            index++;
        }
        return count;
    }

    public String convertDigitsToWords(String string){
        StringBuilder str = new StringBuilder(); //""
        for(char sym : string.toCharArray()){
            if(sym == '1') str.append("один");
            else if(sym == '2') str.append("два");
            else if(sym == '3') str.append("три");
            else str.append(sym);
        }
        return str.toString();
    }

    public void removeEverySecondChar(StringBuilder strB){
        for(int i = strB.length()-1; i>=0; i--){// abcdef(121212) -> ace
            if(i%2==1) strB.deleteCharAt(i);
        }
    }

    public String reverseWordsPreservingSpaces(String str){
        if(str == null) throw new IllegalArgumentException("str must not be null");
        String[] words = str.split("\\s+");//все слова без пробелов
        if(words.length == 0 || (words.length == 1 && words[0].isEmpty())) return str;

        Collections.reverse(Arrays.asList(words));

        Iterator<String> wordIt = Arrays.asList(words).iterator();

        Pattern pattern = Pattern.compile("\\S+");
        Matcher matcher = pattern.matcher(str);
        StringBuilder result = new StringBuilder();
        while (matcher.find()) {
            matcher.appendReplacement(result, wordIt.next());
        }
        matcher.appendTail(result);

        return result.toString();
    }

    public String replaceHexLiteralsWithDecimals(String string){
            if (string == null) {
                return null;
            }
            Pattern pattern = Pattern.compile("0x[0-9A-F]{8}");// шаблон
            Matcher matcher = pattern.matcher(string);
            StringBuilder result = new StringBuilder();

            while (matcher.find()) {
                String hex = matcher.group().substring(2);// в hex записывает всю найденную запись в 16сс, удаляет 0x
                long decimal = Long.parseLong(hex, 16);// из 16сс в 10сс
                matcher.appendReplacement(result, Long.toString(decimal));// число в строку
            }
            matcher.appendTail(result);
            return result.toString();
        }
}