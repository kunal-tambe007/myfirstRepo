package mn.my.pack;

import org.testng.Assert;

public class MVNLEarning1 {

    public static void exposingThisMethodOutSideWorld(){

        System.out.println("Hello World.... This method is for all of you!!!! Enjoy!!!");


        Assert.assertEquals("Test", "Testww");


    }


    public static void main(String[] args) {
        System.out.println("Hello world!");
    }
}