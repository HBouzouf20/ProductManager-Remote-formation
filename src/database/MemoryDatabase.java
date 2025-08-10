package database;

import models.Client;

import java.util.ArrayList;
import java.util.List;

public class MemoryDatabase {
    //Static -> own memory address -> save data (RAM)
    public static final List<Client> CLIENT_DB = new ArrayList<Client>();
}
