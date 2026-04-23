package org.example.parsers;

import org.example.MissionRelated.Mission;

import java.io.File;
import java.io.IOException;

interface Parser {
    Mission parse(File file) throws IOException;
    void setNext (Parser parser);
}
