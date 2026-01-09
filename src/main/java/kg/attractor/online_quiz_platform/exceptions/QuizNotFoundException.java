package kg.attractor.online_quiz_platform.exceptions;

import java.util.NoSuchElementException;

public class QuizNotFoundException extends NoSuchElementException {
    public QuizNotFoundException() {
        super("Quiz not found");
    }
}
