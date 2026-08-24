package dao;

import java.sql.Connection;

import database.DatabaseConnection;

/**
 * This class is used for avoiding code repetition for creating connection every time,
 * since its an abstract method we will not create an object of it, child classes can directly use getConnection method
 */

public abstract class BaseDAO {

    protected Connection getConnection() {

     return DatabaseConnection.getConnection();

    }

}