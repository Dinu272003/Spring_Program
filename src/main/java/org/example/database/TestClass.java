package org.example.database;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class TestClass {
    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("database.xml");

        JdbcTemplate jdbcTemplate = context.getBean("jdbcTemplate", JdbcTemplate.class);

        String sql = "INSERT INTO springJdbc(id, fname, lname, address) VALUES (?, ?, ?, ?)";

//        jdbcTemplate.update(sql, 1, "Dinesh", "Shrirame", "Nanded");

        System.out.println("Successfully Inserted...");
    }
}
