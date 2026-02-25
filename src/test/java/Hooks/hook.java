package Hooks;

import BaseClass.Baseclass;
import io.cucumber.java.Before;

public class hook {
	Baseclass base=new Baseclass();
	@Before
	public void intialize() {
		base.browserlaunch();
		
		
	}
	

}
