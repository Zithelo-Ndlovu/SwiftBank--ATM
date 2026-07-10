package model;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.lang.reflect.Type;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonDeserializationContext;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DataManager {
    private String filePath;
    private Gson gson;
    
    public DataManager(String filePath) {
        this.filePath = filePath;
        this.gson = new GsonBuilder()
    .setPrettyPrinting()
    .registerTypeAdapter(LocalDate.class, new JsonSerializer<LocalDate>() {
        @Override
        public JsonElement serialize(LocalDate src, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(src.toString());
        }
    })
    .registerTypeAdapter(LocalDate.class, new JsonDeserializer<LocalDate>() {
        @Override
        public LocalDate deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            return LocalDate.parse(json.getAsString());
        }
    })
    .registerTypeAdapter(LocalDateTime.class, new JsonSerializer<LocalDateTime>() {
        @Override
        public JsonElement serialize(LocalDateTime src, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(src.toString());
        }
    })
    .registerTypeAdapter(LocalDateTime.class, new JsonDeserializer<LocalDateTime>() {
        @Override
        public LocalDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            return LocalDateTime.parse(json.getAsString());
        }
    })
    .create();
    }

    public void saveAccounts(ArrayList<Account> accounts) {
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(accounts, writer);
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    public ArrayList<Account> loadAccounts() {
        ArrayList<Account> accounts = new ArrayList<>();
        try (FileReader reader = new FileReader(filePath)) {
            if (!reader.ready()) return accounts;
            JsonArray jsonArray = gson.fromJson(reader, JsonArray.class);
            if (jsonArray == null) return accounts;
            for (JsonElement element : jsonArray) {
                JsonObject obj = element.getAsJsonObject();
                String type = obj.get("type").getAsString();
                if (type.equals("savings")) {
                    SavingsAccount sa = gson.fromJson(obj, SavingsAccount.class);
                    accounts.add(sa);
                } else if (type.equals("current")) {
                    CurrentAccount ca = gson.fromJson(obj, CurrentAccount.class);
                    accounts.add(ca);
                }
            }
        } catch (IOException e) {
            System.out.println("No existing accounts file found, starting fresh.");
        }
        return accounts;
    }
}
