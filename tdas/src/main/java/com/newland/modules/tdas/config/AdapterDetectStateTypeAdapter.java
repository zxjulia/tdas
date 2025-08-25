package com.newland.modules.tdas.config;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.newland.modules.tdas.domain.datacollection.enums.AdapterDetectState;

import java.io.IOException;

public class AdapterDetectStateTypeAdapter extends TypeAdapter<Integer> {
    
    @Override
    public void write(JsonWriter out, Integer value) throws IOException {
        if (value == null) {
            out.nullValue();
        } else {
            AdapterDetectState state = AdapterDetectState.fromCode(value);
            out.value(state != null ? state.getTerminalString() : value.toString());
        }
    }

    @Override
    public Integer read(JsonReader in) throws IOException {
        if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        
        if (in.peek() == com.google.gson.stream.JsonToken.NUMBER) {
            return in.nextInt();
        } else {
            String strValue = in.nextString();
            return AdapterDetectState.codeFromTerminalString(strValue);
        }
    }
}