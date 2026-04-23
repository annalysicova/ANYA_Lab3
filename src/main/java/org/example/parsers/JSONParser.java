package org.example.parsers;

import org.example.Mission;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JSONParser extends BaseHandler {
    @Override
    public Mission parse(File file) throws IOException {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(file, Mission.class);
        }
        catch (Exception e)
        {
           return super.parse(file);
        }
    }
}
