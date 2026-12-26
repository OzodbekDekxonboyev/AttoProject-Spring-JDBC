package demo.uz.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TableRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createTable(){
        String sql = "create  table if not exists profile(" +
                " id serial primary key ," +
                " name varchar(25) not null ," +
                " surname varchar(25) not null ," +
                " pswd varchar not null ," +
                " phone varchar(12) unique not null ," +
                " created_date timestamp default now()," +
                " visible boolean default true," +
                " status varchar(20) not null ," +
                " role varchar (25) not null )";

        jdbcTemplate.execute(sql);
    }
}
