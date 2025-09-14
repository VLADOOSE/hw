package org.openjfx.step9_Test.topic1_Junit.task3_PasswordValidator;

public class PasswordValidator {
    public static boolean isValid(String password) {
        if(password == null){
            return false; //добавил проверку на null
        }
        password = password.replace(" ", "");//убираем пробелы,
        // их нельзя считать за символы
        return password.length() >= 8 && password.matches(".*\\d.*");
    }
}
