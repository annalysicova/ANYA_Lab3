package org.example.parsers;

import org.example.MissionRelated.Mission;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

class JSONParser extends BaseHandler {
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

    static JSONParser t;
    static JSONParser getInstance() {
        if (t == null)
        {
            t = new JSONParser();
        }
        return t;
    }
}
