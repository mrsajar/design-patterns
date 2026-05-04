package BuilderPattern;

public class callingBuilder {
    public static void main(String[] args) {
        Student student = new Student.StudentBuilder()
                .name("aman")
                .id(22423L)
                .age(34)
                .build();
    }
}
