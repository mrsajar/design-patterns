package MappingRelation;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "passports")
public class Passport {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @OneToOne(mappedBy = "passports")
    private User user;


}
