package com.hotel.repository;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.time.LocalDate;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

public class FileHandler {

    // 🔴 FIX: HANDLE LocalDate
    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapter(LocalDate.class, new JsonSerializer<LocalDate>() {
                public JsonElement serialize(LocalDate date, Type type,
                                             JsonSerializationContext context) {
                    return new JsonPrimitive(date.toString());
                }
            })
            .registerTypeAdapter(LocalDate.class, new JsonDeserializer<LocalDate>() {
                public LocalDate deserialize(JsonElement json, Type type,
                                             JsonDeserializationContext context) {
                    return LocalDate.parse(json.getAsString());
                }
            })
            .create();

    public static void save(Object data, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            gson.toJson(data, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static <T> T load(String filename, Type type) {
        try (FileReader reader = new FileReader(filename)) {
            return gson.fromJson(reader, type);
        } catch (Exception e) {
            return null;
        }
    }
}