package db;

import kg.db.beans.Actor;
import kg.db.db_utils.Db_Connection;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

public class ActorTest {

    @Test
    void actorTest() throws SQLException {
        Db_Connection.openConnection("postgres");
        Actor.getAllActors().forEach(System.out::println);

        Actor actor = Actor.getBy("actor_id", 1);
        System.out.println(actor);
    }

}
