package SampleTest;

import org.testng.annotations.Test;


import static packge.methodchaingclsA.*;
public class MethodchainngrunnerofA {

	@Test
	public void sampleTest() {
		//A a1 = new A();
		a().b().c().d();
	}
}


