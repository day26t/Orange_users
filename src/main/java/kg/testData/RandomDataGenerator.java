package kg.testData;

import kg.rest.models.User;
import com.github.javafaker.Faker;

public class RandomDataGenerator {
    private static final Faker faker = new Faker();
    private static final String[] GENDERS = {"male", "female"};
    private static final String[] STATUSES = {"active", "inactive"};

    public static User generateRandomUser() {
        return User.builder()
                .name(faker.name().fullName())
                .email(faker.internet().emailAddress())
                .gender(randomGender())
                .status(randomStatus())
                .build();
    }

    public static User generateActiveUser() {
        return User.builder()
                .name(faker.name().fullName())
                .email(faker.internet().emailAddress())
                .gender(randomGender())
                .status("active")
                .build();
    }

    public static User generateInactiveUser() {
        return User.builder()
                .name(faker.name().fullName())
                .email(faker.internet().emailAddress())
                .gender(randomGender())
                .status("inactive")
                .build();
    }

    public static User generateMaleUser() {
        return User.builder()
                .name(faker.name().fullName())
                .email(faker.internet().emailAddress())
                .gender("male")
                .status(randomStatus())
                .build();
    }

    public static User generateFemaleUser() {
        return User.builder()
                .name(faker.name().fullName())
                .email(faker.internet().emailAddress())
                .gender("female")
                .status(randomStatus())
                .build();
    }

    private static String randomGender() {
        return GENDERS[faker.random().nextInt(GENDERS.length)];
    }

    private static String randomStatus() {
        return STATUSES[faker.random().nextInt(STATUSES.length)];
    }
}
