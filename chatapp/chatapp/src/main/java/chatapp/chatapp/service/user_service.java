package chatapp.chatapp.service;

import chatapp.chatapp.model.user;
import chatapp.chatapp.repo.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
public class user_service
{
    @Autowired
    private userRepo userRepo;

    public boolean saveuser(user user)
    {

        boolean existUSer=userRepo.existsByUserEmail(user.getUserEmail());
        if(existUSer)
        {
            return false;
        }
            try
            {
                userRepo.save(user);
                return true;
            }
            catch (Exception e)
            {
                e.printStackTrace();
                return false;
            }
    }
    public user  logininuser(String userEmail,String Password)
    {
               user  validuser=userRepo.findByUserEmail(userEmail);
               if(validuser != null&& validuser.getPassword().equals(Password))
               {
                 return validuser ;
               }

               return null;
    }


}
