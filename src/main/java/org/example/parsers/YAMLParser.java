package org.example.parsers;

import org.example.Mission;
import tools.jackson.dataformat.yaml.YAMLMapper;

import java.io.File;
import java.io.IOException;

public class YAMLParser extends BaseHandler{
    @Override
    public Mission parse(File file) throws IOException {
        try {
            YAMLMapper mapper = new YAMLMapper();
            return mapper.readValue(file, Mission.class);
        } catch (Exception e) {
            return super.parse(file);
        }
    }
}
