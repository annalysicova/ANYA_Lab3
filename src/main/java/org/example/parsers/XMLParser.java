package org.example.parsers;

import org.example.Mission;
import tools.jackson.dataformat.xml.XmlMapper;

import java.io.File;
import java.io.IOException;

public class XMLParser extends BaseHandler {

    @Override
    public Mission parse(File file) throws IOException {
        try {
            XmlMapper mapper = new XmlMapper();
            return mapper.readValue(file, Mission.class);
        }
        catch (Exception e)

        {return super.parse(file);}
    }
}
