package testpkg;

import org.testng.annotations.Test;

import basepkg.Base_cls;
import datadriven.Datadriven_cls;
import pagepkg.Checkout_page;
import pagepkg.Living_room;
import pagepkg.Login_page;

public class Checkout_test extends Base_cls 
{
	@Test
	
	public void dis() throws Exception
	{
		Login_page obj=new Login_page(driver);
		obj.login();
		
		String xl="C:\\Users\\lenovo\\Desktop\\selenium works\\login5.xlsx";
		String sheet="login4";
		int rowCount=Datadriven_cls.getRowCount(xl,sheet);
		
		for(int i=1;i<rowCount;i++) {
			String email=Datadriven_cls.getCellValString(xl,sheet,i,0);
			System.out.println("email---"+email);
			
			String pwd=Datadriven_cls.getCellValString(xl,sheet,i,1);
			System.out.println("password---"+pwd);
			
			
			obj.display(email, pwd);
			
			
		}
		
		 
		 
		Living_room ob=new  Living_room(driver);
		ob.login();
		Checkout_page obj1=new Checkout_page(driver);
		obj1.method();
		obj1.methd();
		
		
		
		
		
		
	}

}
