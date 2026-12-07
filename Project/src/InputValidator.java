import java.util.regex.Pattern;
public final class InputValidator {
    private InputValidator(){}
    public static boolean email(String s){return Pattern.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$",s);}
    public static boolean phone(String s){return Pattern.matches("^[+0-9][0-9 ()-]{6,19}$",s);}
    public static String clean(String s){return s==null?"":s.trim();}
    public static int month(String s){try{int m=Integer.parseInt(s);return m>=1&&m<=12?m:-1;}catch(Exception e){return -1;}}
}
