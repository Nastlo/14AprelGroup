package lesson60;

import java.util.Locale;
import java.util.ResourceBundle;

public class Main {

    public static void main(String[] args) {

        Locale locale = new Locale("az", "AZ");

        ResourceBundle bundle = ResourceBundle.getBundle("lesson60.app", locale);

        for (String key : bundle.keySet()) {
            System.out.println(key + " = " + bundle.getString(key));
        }

    }
}