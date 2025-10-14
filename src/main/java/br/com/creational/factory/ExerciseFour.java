package br.com.creational.factory;

import java.util.Calendar;

public class ExerciseFour {


    public static void main(String[] args) {

        //Calendar interface provides some contracts to return determined type of return
        // while the user don't know the details of the implementation.
        Calendar calendar = Calendar.getInstance();
        System.out.println(Calendar.getAvailableCalendarTypes());
        System.out.println(calendar);
        System.out.println(calendar.get(Calendar.DAY_OF_MONTH));



        Website site = WebsiteFactory.getWebsite(WebsiteType.BLOG);

        System.out.println(site.getPages());

        site = WebsiteFactory.getWebsite(WebsiteType.SHOP);

        System.out.println(site.getPages());
    }
}
