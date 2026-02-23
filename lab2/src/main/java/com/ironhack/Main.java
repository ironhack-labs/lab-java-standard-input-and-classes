package com.ironhack;

import java.io.FileWriter;
public class Main {
            public static void main(String[] args) throws Exception {

                try (FileWriter writer = new FileWriter("demo.txt", true)) {
                    for (int i = 0; i < 10; i++) {
                        Intern intern1 = new Intern("Intern " + i, i + 20, "email + " + i, i + 800, 20000);
                        writer.write(intern1.getInfo());
                        writer.write(System.lineSeparator());

                    }
                }
            }
        }

