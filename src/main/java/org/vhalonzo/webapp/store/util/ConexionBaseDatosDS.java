package org.vhalonzo.webapp.store.util;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class ConexionBaseDatosDS {

    public static Connection getConnection() throws SQLException, NamingException {
        Context initContext = null;
        DataSource ds = null;

        initContext = new InitialContext();
        Context envContext = (Context) initContext.lookup("java:/comp/env");
        ds = (DataSource) envContext.lookup("jdbc/mysqlDB");
        Connection conn = ds.getConnection();
        return conn;

    }
}
