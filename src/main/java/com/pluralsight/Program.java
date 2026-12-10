package com.pluralsight;

import com.mysql.cj.x.protobuf.MysqlxPrepare;
import com.pluralsight.models.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.*;

public class Program {


    public static void main(String[] args) throws SQLException {


        UserInterface ui = new UserInterface();
        ui.start();


    }

}
