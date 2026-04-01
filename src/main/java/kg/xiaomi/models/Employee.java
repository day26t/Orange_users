package kg.xiaomi.models;

import lombok.*;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@EqualsAndHashCode
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Employee {
    String firstName;
    String lastName;
    int age;
    String eMail;
    int salary;
    String department;


}
