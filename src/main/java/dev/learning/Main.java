package dev.learning;

import dev.learning.processor.OperationType;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("dev.learning");
        OperationsConsoleListener listener = context.getBean(OperationsConsoleListener.class);

        listener.listenConsole();
    }
}