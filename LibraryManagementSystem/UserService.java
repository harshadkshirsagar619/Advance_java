package LibraryManagementSystem;

import java.util.HashMap;
import java.util.Map;

public class UserService {


    Map<String,User> userMap = new HashMap<>();

    public boolean registerUser(String username,String password,String fullName,String contact)
    {
        if(userMap.containsKey(username))
        {
            System.out.println("User Name already Exits");
            return false;
        }

        User user = new User(username,password,fullName,contact);
        userMap.put(username,user);
        System.out.println("Registration Successfully Done");
        return true;
    }

    public boolean LoginUser(String username,String password)
    {
        if(!userMap.containsKey(username))
        {
            System.out.println("Invalid UserName");
            return false;
        }
        User user = userMap.get(username);
        if(!user.getPassword().equals(password))
        {
            System.out.println("Invalid Password");
            return false;
        }
        System.out.println("Logging Successfully : "+username);
        return true;
    }

    public void loggingOut()
    {
        System.exit(0);
    }
}
