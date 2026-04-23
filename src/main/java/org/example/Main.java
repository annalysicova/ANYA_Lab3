package org.example;

import org.example.parsers.ChoiceOfParser;

public class Main {
    public static void main(String[] args)
    {
        Output.Output(new ChoiceOfParser().parse(Input.input()));
    }
}
