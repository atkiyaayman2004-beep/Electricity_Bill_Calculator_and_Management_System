import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.*;
import java.util.Base64;
public final class PasswordManager {
    private static final SecureRandom RANDOM=new SecureRandom(); private PasswordManager(){}
    public static String salt(){byte[] b=new byte[16];RANDOM.nextBytes(b);return Base64.getEncoder().encodeToString(b);}
    public static String hash(char[] password,String salt){try{PBEKeySpec s=new PBEKeySpec(password,Base64.getDecoder().decode(salt),120000,256);byte[] h=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(s).getEncoded();s.clearPassword();return Base64.getEncoder().encodeToString(h);}catch(Exception e){throw new IllegalStateException("Password hashing unavailable",e);}}
    public static boolean valid(char[] p){String s=new String(p);return s.length()>=8&&s.matches(".*[A-Z].*")&&s.matches(".*[a-z].*")&&s.matches(".*[0-9].*")&&s.matches(".*[^A-Za-z0-9].*");}
    public static boolean matches(char[] p,String salt,String hash){return MessageDigest.isEqual(hash(p,salt).getBytes(java.nio.charset.StandardCharsets.UTF_8),hash.getBytes(java.nio.charset.StandardCharsets.UTF_8));}
}
