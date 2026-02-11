package encryption;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * private Key:AcO3tEam@j!tu_#1
 */
public class EncrypAndDecryptUtility {

	public String encrypt(String input,String secretKey) throws Exception
	{
		SecretKeySpec secretkeyspec=new SecretKeySpec(secretKey.getBytes(),"AES");
		IvParameterSpec ivparameterspec=new IvParameterSpec("4234567890123456".getBytes());
		Cipher cipher=Cipher.getInstance("AES/CBC/PKCS5Padding");
		cipher.init(Cipher.ENCRYPT_MODE,secretkeyspec,ivparameterspec);
		byte[] encrypted=cipher.doFinal(input.getBytes());
		return Base64.getEncoder().encodeToString(encrypted);
		
	}
	public String decrypt(String input,String secretKey) throws IllegalBlockSizeException,
	BadPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, 
	NoSuchAlgorithmException, NoSuchPaddingException {
		SecretKeySpec secretkeyspec=new SecretKeySpec(secretKey.getBytes(),"AES");
		IvParameterSpec ivparameterspec=new IvParameterSpec("4234567890123456".getBytes());
		Cipher cipher=Cipher.getInstance("AES/CBC/PKCS5Padding");
		cipher.init(Cipher.DECRYPT_MODE,secretkeyspec,ivparameterspec);
		byte[] decrypted=cipher.doFinal(Base64.getDecoder().decode(input));
		return new String(decrypted);
		
	
		
	}
}
