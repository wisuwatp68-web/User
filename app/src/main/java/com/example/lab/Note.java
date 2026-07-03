package com.example.lab;

public class Note {

        // Attributes
        String title;
        String content;
        String createdDate;

        // Method
        public void getSummary() {
            System.out.println("Title : " + title);
            System.out.println("Content : " + content);
            System.out.println("Created Date : " + createdDate);
        }
    }