package chatapp.chatapp.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "user_account")
public class user
{
      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY )
      private int ID;

      private String userEmail;

      private String Password;

      public String getUserEmail() {
            return userEmail;
      }

      public void setUserEmail(String userEmail) {
            this.userEmail = userEmail;
      }

      public String getPassword() {
            return Password;
      }

      public void setPassword(String password) {
            Password = password;
      }
}
