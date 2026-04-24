package org.example.parsers;

import org.example.MissionRelated.Mission;

import java.io.File;

public class ChoiceOfParser {
    JSONParser jsonParser = JSONParser.getInstance();
    XMLParser xmlParser = XMLParser.getInstance();
    TXTParser txtParser = TXTParser.getInstance();
    NEWTXTParser newtxtParser = NEWTXTParser.getInstance();
    NoFormatParser noFormatParser = NoFormatParser.getInstance();
    YAMLParser yamlParser = YAMLParser.getInstance();

    public Mission parse(File file) {
        jsonParser.setNext(xmlParser);
        xmlParser.setNext(txtParser);
        txtParser.setNext(newtxtParser);
        newtxtParser.setNext(noFormatParser);
        noFormatParser.setNext(yamlParser);

        try {
            return jsonParser.parse(file);
        } catch (Exception e) {
            System.out.println("Ошибка! " + e.fillInStackTrace());
            return null;
        }
    }

}
