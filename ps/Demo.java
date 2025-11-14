import java.util.*;
class Main {
    public static void removeDigits(String str){
       StringBuilder sb = new StringBuilder();
       for(int i = 0; i < str.length(); i++){
           char ch = str.charAt(i);
           if(ch >= 'a' && ch <= 'z'){
               sb.append(ch);
           }
       }
       System.out.println(sb.reverse());
    }
    public static void main(String[] args) {
       removeDigits("hi how are you!, i am laernin' java&pyhtno ");
    }
}