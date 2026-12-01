// High level modules should not directly depend on low level modules rather both should depend on abstractions.

class MySQLDatabase { // Low-level module
    public void saveToSQL(String data) {
        System.out.println(
                "Executing SQL Query: INSERT INTO users VALUES('"
                        + data + "');");
    }
}

class MongoDBDatabase { // Low-level module
    public void saveToMongo(String data) {
        System.out.println(
                "Executing MongoDB Function: db.users.insert({name: '"
                        + data + "'})");
    }
}

class UserService { // High-Level module
    private final MySQLDatabase sqlDb = new MySQLDatabase();

    private final MongoDBDatabase mongoDb = new MongoDBDatabase();

    public void storeUserToSQL(String user) {
        sqlDb.saveToSQL(user);
    }

    public void storeUserToMongoDB(String user) {
        mongoDb.saveToMongo(user);
    }
}

class DIPViolated {
    public static void main(String[] args) {
        UserService service = new UserService();
        service.storeUserToSQL("JD");
        service.storeUserToMongoDB("DEB");
    }
}