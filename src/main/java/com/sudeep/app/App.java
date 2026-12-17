package com.sudeep.app;

public class App {
    public static String greeting() {
        return "Hello from the Jenkins and Docker CI/CD pipeline!";
    }

    public static void main(String[] args) {
        System.out.println(greeting());
        System.out.println("Build, test, package and container steps completed successfully.");
    }
}
