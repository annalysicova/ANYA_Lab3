package org.example.parsers;

import org.example.Mission;

import java.io.File;
import java.io.IOException;

public class BaseHandler implements Parser {
    Parser next;

    @Override
    public void setNext (Parser parser)
    {
        next = parser;
    }

    @Override
    public Mission parse(File file) throws IOException {
        if (next != null)
        {
            return next.parse(file);
        }
        else
        {
            System.err.println("Для данного файла нет подходящего парсера");
        }
    }
}
