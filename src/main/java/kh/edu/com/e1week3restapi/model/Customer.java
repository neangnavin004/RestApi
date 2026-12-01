package kh.edu.com.e1week3restapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "e1_customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // number auto increment
    private Integer id;

    @Column(unique = true,length = 38)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private Boolean status;

    @OneToOne(mappedBy = "customer")
    private User user;
}

