package meditrack.Utils;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import meditrack.Exceptions.InvalidDataException;

public class Validator {

    public static int parseIntInput(String input, String fieldName) throws InvalidDataException {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new InvalidDataException(fieldName + " must be a valid number.");
        }
    }

    public static String parseStringInput(String input, String fieldName) throws InvalidDataException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidDataException(fieldName + " cannot be empty");
        }
        return input.trim();
    }

    public static Date parseDateInput(String input, String fieldName)
            throws InvalidDataException {

        if (input == null || input.trim().isEmpty()) {
            throw new InvalidDataException(
                    fieldName + " cannot be empty");
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        sdf.setLenient(false);

        try {
            java.util.Date utilDate = sdf.parse(input.trim());
            return new java.sql.Date(utilDate.getTime());

        } catch (ParseException e) {
            throw new InvalidDataException(
                    fieldName + " must be in dd-MM-yyyy format.");
        }
    }
}
