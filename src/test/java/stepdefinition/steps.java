package stepdefinition;

import BaseClass.Baseclass;
import PageO.page;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class steps extends Baseclass{
	
	page pg;
	@Given("launch the flipkart application")
	public void launch_the_flipkart_application() {
		URL("https://www.amazon.in/");
		pg=new page();
		
	}

	@When("User Search the lipstick")
	public void user_search_the_lipstick() {
		SearchClick(pg.getSearch(), "lipstick");
		scrolldown();
		ButtonClick(pg.getbrand());
		ButtonClick(pg.getfirstproduct());
		gettext(pg.gettext());
	
		
	
	}

	
		
	}



