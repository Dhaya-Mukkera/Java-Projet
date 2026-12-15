package com.example.ems.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.transaction.CannotCreateTransactionException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({CannotCreateTransactionException.class, DataAccessResourceFailureException.class})
    public String databaseDown(Model model) {
        model.addAttribute("title", "Database connection failed");
        model.addAttribute("message", "The application cannot reach MySQL right now. "
                + "Check that MySQL is running and the settings in application.properties are correct.");
        return "error";
    }

    @ExceptionHandler(DataAccessException.class)
    public String databaseError(Model model) {
        model.addAttribute("title", "Database error");
        model.addAttribute("message", "Your request could not be saved. Please check your input and try again.");
        return "error";
    }
}
