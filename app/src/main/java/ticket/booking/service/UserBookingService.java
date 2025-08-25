package ticket.booking.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.User;
import ticket.booking.utils.UserServiceUtils;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class UserBookingService {
    private User user;

    private List<User> userList;
    private  ObjectMapper mapper = new ObjectMapper();
    private static final String USER_PATH="../localDb/users.json";

    public  UserBookingService(User user1) throws IOException {
      this.user = user1;
      File users = new File(USER_PATH);
      userList=mapper.readValue(users, new TypeReference<List<User>>(){});
    }

    public Boolean login(){
        Optional<User> foundUser=userList.stream().map(user1 ->{
            return user1.getName().equals(user.getName()) && UserServiceUtils.checkPassword(user.getPassword(), user1.getPassword());
        }).findFirst();

        return foundUser.isPresent();
    }

    public Boolean register(User user){
        try{
            userList.add(user);
            saveUserToFile();
        }catch (Exception e){
            return false;
        }
        return true;
    }

    private void saveUserToFile() throws IOException {
        File userfile = new File(USER_PATH);
        mapper.writeValue(userfile, userList);
    }
}
