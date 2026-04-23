package org.example;

import org.example.parsers.JSONParser;
import org.example.parsers.TXTParser;
import org.example.parsers.XMLParser;
import org.example.parsers.YAMLParser;

import java.io.File;
import java.io.IOException;

public class ChoiceOfParser {
    public static Mission parse(File file) {
        JSONParser jsonParser = new JSONParser();
        XMLParser xmlParser = new XMLParser();
        TXTParser txtParser = new TXTParser();
        YAMLParser yamlParser = new YAMLParser();

        jsonParser.setNext(xmlParser);
        xmlParser.setNext(txtParser);
        txtParser.setNext(yamlParser);

        try {
            return jsonParser.parse(file);
        } catch (Exception e) {
            System.out.println("Ошибка! " + e.fillInStackTrace());
            return null;
        }
    }

}
