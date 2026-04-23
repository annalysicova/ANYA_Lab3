package org.example.parsers;

import org.example.MissionRelated.Mission;

import java.io.File;

public class ChoiceOfParser {
    JSONParser jsonParser = JSONParser.getInstance();
    XMLParser xmlParser = XMLParser.getInstance();
    TXTParser txtParser = TXTParser.getInstance();
    YAMLParser yamlParser = YAMLParser.getInstance();

    public Mission parse(File file) {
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
