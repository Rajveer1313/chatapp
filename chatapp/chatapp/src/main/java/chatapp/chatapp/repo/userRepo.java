package chatapp.chatapp.repo;

import chatapp.chatapp.model.user;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepo extends JpaRepository<user,Integer>
{
         public  user findByUserEmail(String userEmail);
            boolean existsByUserEmail(String userEmail);


}
