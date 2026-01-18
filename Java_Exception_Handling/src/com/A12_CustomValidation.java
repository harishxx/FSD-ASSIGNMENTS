package com;
class EmptyInputException extends Exception {
    EmptyInputException(String msg) {
        super(msg);
    }
}

class LengthException extends Exception {
    LengthException(String msg) {
        super(msg);
    }
}

class Validator {
    static void validate(String input) throws Exception {
        if (input == null || input.isEmpty()) {
            throw new EmptyInputException("Input is empty");
        }
        if (input.length() < 5) {
            throw new LengthException("Input length is too short");
        }
    }
}

public class A12_CustomValidation {
    public static void main(String[] args) {
        String data = "abc"; // example input

        try {
            Validator.validate(data);
        } catch (EmptyInputException | LengthException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Other validation error");
        }
    }
}
