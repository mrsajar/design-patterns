package BuilderPattern;

import lombok.Builder;

@Builder
public class Student {

    private Long id;

    private String name;

    private String address;

    private int age;
}
