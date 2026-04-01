package kg.utilsfile;

import org.aeonbits.owner.Config;

@Config.Sources({"classpath:app.properties"})
public interface AppConfig extends Config {

    @Key("base.url")
    String baseUrl();

    @Key("gorest.base.url")
    String gorestBaseUrl();

    @Key("bearer.token")
    String bearerToken();
}
