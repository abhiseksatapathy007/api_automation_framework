package com.api.framework.helper;

import java.io.File;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.testng.Assert;

/**
 * Common utility functions for API automation
 */
public class CommonFunctions {

    public String GetCurrentTimeStamp() {
        Format f = new SimpleDateFormat("MMM dd yyyy HH:mm:ss.SSS zzz");
        String strDate = f.format(new Date());
        return strDate;
    }

    public String getCurrentDate() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = currentDate.format(formatter);
        return formattedDate;
    }

    public String getDateAfterSubtraction(int daysToSubtract) {
        LocalDate currentDate = LocalDate.now();
        LocalDate newDate = currentDate.minusDays(daysToSubtract);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = newDate.format(formatter);
        return formattedDate;
    }

    public boolean isFileDownloaded(String downloadPath, String fileName) {
        boolean flag = false;
        File dir = new File(downloadPath);
        File[] dir_contents = dir.listFiles();

        if (dir_contents != null) {
            for (int i = 0; i < dir_contents.length; i++) {
                if (dir_contents[i].getName().contains(fileName))
                    return flag = true;
            }
        }

        return flag;
    }

    public String[] splitstring(String splittext, String splitchar) {
        splitchar = "\\(";
        String[] output = splittext.split(splitchar);

        return output;

    }

    public boolean comparelist(List<String> List1, List<String> List2) {
        boolean match = false;

        if (List1.equals(List2)) {
            System.out.println("Same");
            match = true;
        } else {
            System.out.println("Not Same");

        }
        return match;

    }

    // To generate a random String value
    public String getSaltString() {
        String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 4) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltStr = salt.toString();
        return saltStr;

    }

    public String getSaltStringBlock() {
        String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 4) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltStr = salt.toString();
        return saltStr;

    }

    public String getSaltStringSmall() {
        String SALTCHARS = "qwertyuiopasdfghjklzxcvbnm";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 4) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltStr = salt.toString();
        return saltStr;

    }

    public String getSaltStringNumber() {
        String SALTCHARS = "0123456789";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 4) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltStr = salt.toString();
        return saltStr;

    }

    public String getSaltStringSpecial() {
        String SALTCHARS = "@*()_-\\/.";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 4) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltStr = salt.toString();
        return saltStr;

    }

    public String getSaltStringSpecialAlphaNumeric() {
        String SALTCHARS = "@*()_-\\/.123456789ABCDEFGHIJKLMNopqrstwvxyz";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 4) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltStr = salt.toString();
        return saltStr;

    }

    public void Sort2Strings(String string1, String string2) {
        String[] array1 = { string1.toLowerCase(), string2.toLowerCase() };
        String[] array2 = { string1.toLowerCase(), string2.toLowerCase() };
        Arrays.sort(array2);
        Assert.assertTrue(Arrays.equals(array1, array2));
    }

    public void Sort2Dates(String Date1, String Date2) throws ParseException {
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        Date DateRes1 = df.parse(Date1);
        Date DateRes2 = df.parse(Date2);

        if (DateRes1.compareTo(DateRes2) < 0) {
            System.out.println("Sort By Date" + "Pass");
        }

        else {
            System.out.println("Sort By Date" + "Fail");
        }

    }

    // .To Print Future Dates
    public String addDaysToDate(String date, String days) {
        Calendar c = Calendar.getInstance();
        DateFormat df = new SimpleDateFormat("MMM dd yyyy HH:mm:ss.SSS zzz");
        try {
            Date myDate = df.parse(date.trim());
            c.setTime(myDate);
            c.add(Calendar.DATE, Integer.parseInt(days));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        String toDate = df.format(c.getTime());
        return toDate;
    }

    // .To Print Past Dates
    public String subtractDaysFromDate(String date, String days) {
        Calendar c = Calendar.getInstance();
        DateFormat df = new SimpleDateFormat("MMM dd yyyy HH:mm:ss.SSS zzz");
        try {
            Date myDate = df.parse(date.trim());
            c.setTime(myDate);
            c.add(Calendar.DATE, (Integer.parseInt(days) * -1));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        String toDate = df.format(c.getTime());
        return toDate;
    }

    public String addHoursToJavaUtilDate(String date, String seconds) {
        Calendar c = Calendar.getInstance();
        DateFormat df = new SimpleDateFormat("MMM dd yyyy HH:mm:ss.SSS zzz");
        try {
            Date myDate = df.parse(date.trim());
            c.setTime(myDate);
            c.add(Calendar.SECOND, (Integer.parseInt(seconds) * -1));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        String toDate = df.format(c.getTime());
        return toDate;
    }

    public long toEpochTime(String inputDate) {
        String strDate = inputDate;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMM dd yyyy HH:mm:ss.SSS zzz");
        ZonedDateTime zdt = ZonedDateTime.parse(strDate, dtf);
        long epochDate = zdt.toInstant().toEpochMilli();
        return epochDate;
    }

    public String generateRandomDecimalAsString() {
        // Create a Random object
        Random random = new Random();

        // Generate a random decimal value between 0 and 1
        double randomValue = random.nextDouble();

        // Format the decimal value as a string with two decimal places
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        String formattedDecimal = decimalFormat.format(randomValue);

        return formattedDecimal;
    }
}

