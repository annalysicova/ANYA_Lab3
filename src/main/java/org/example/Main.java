package org.example;

import org.example.output.FullOutput;
import org.example.output.PrimaryOutput;
import org.example.parsers.ChoiceOfParser;

public class Main {
    public static void main(String[] args)
    {
        new FullOutput().print(new ChoiceOfParser().parse(Input.input()));
    }
}
