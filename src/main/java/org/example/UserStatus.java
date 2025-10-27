package org.example;

import org.apache.commons.lang3.NotImplementedException;

import java.util.Hashtable;
import java.util.Map;

public class UserStatus {
    private Map<String, UserData> db;
    final private String dbName;

    public UserStatus(String dbName) {
        this.dbName = dbName;
        try {
            this.load();
        } catch (Exception e) {
            this.create();
        }
    }

    private void load() {
        throw new NotImplementedException("to do load");
    }

    private void create() {
         db = new Hashtable<>();
    }

    public void save() {
        throw new NotImplementedException("to do save");
    }

    public boolean add(UserData d) {
        try {
            db.put(d.getChatId(), d);
            return true;
        } catch (Exception e) {
            return false;
        }

    }

    public boolean existsById(String chatId) {
        return db != null && db.containsKey(chatId);
    }

    public UserData getById(String chatId) {
        return db.get(chatId);
    }
}
