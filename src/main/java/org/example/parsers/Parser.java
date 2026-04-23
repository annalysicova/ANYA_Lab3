package org.example.parsers;

import org.example.Mission;

import java.io.File;
import java.io.IOException;

public interface Parser {
    Mission parse(File file) throws IOException;
    void setNext (Parser parser);
}
