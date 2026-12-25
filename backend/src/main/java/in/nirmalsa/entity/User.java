package in.nirmalsa.entity;
import jakarta.persistence.*;
@Entity @Table(name="app_users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String name;
 @Column(nullable=false,unique=true) public String email;
 @Column(nullable=false) public String passwordHash;
 protected User(){}
 public User(String name,String email,String hash){this.name=name;this.email=email;passwordHash=hash;}
}
