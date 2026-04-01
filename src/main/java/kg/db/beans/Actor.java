package kg.db.beans;

import kg.db.db_utils.Db_Connection;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.apache.commons.dbutils.BeanProcessor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@AllArgsConstructor
@Builder
@EqualsAndHashCode
@Getter
@Setter
@ToString
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Actor {

    Integer actor_id;
    String first_name;
    String last_name;
    String last_update;

    public static List<Actor> getAllActors() throws SQLException {
        String query = "select * from actor;";
        try(ResultSet resultSet = Db_Connection.makeQuery(query)){
            return new BeanProcessor().toBeanList(resultSet, Actor.class);
        }
    }

    public static Actor getBy(String column, int value) throws SQLException {
        String query = "select * from actor where " + column + " =? ;";
        ResultSet resultSet = Db_Connection.makeQuery(query, value);
        if(!resultSet.next()){
            return null;
        }else{
            return new BeanProcessor().toBean(resultSet, Actor.class);
        }
    }


}
