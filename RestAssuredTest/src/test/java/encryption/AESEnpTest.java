package encryption;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.testng.annotations.Test;

public class AESEnpTest {

	@Test
	public void sampleTest() throws Exception {
		//FOR both side we need private key
		
		String privateKey="AcO3tEam@j!tu_#1";
		String data="rupali";
		
		EncrypAndDecryptUtility ed=new EncrypAndDecryptUtility();
		System.out.println(ed.encrypt(data,privateKey));
		System.out.println(ed.decrypt("k6b9gf8qOr6P0OGeVVre/Q==",privateKey));
	}
}
