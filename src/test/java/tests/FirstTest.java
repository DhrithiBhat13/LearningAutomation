package tests;

import Base.BaseTest;
import org.testng.annotations.Test;

public class FirstTest extends BaseTest {
    @Test
    public void verifyTitle(){
        page.navigate("https://www.google.com/ncr");
        //optional
        if(page.isVisible("button:has-text('Accept All')")){
            page.click("button:has-text('Accept All')");
        }

        System.out.println("Page title is: "+page.title());

    }
//    public static void main(String [] args){
//
//
//    }
}
