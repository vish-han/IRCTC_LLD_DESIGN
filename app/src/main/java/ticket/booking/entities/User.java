package ticket.booking.entities;

import java.util.List;

public class User {
    private String name;

    private String password;

    private String hashedPassword;

    private List<Ticket> ticketsBooks;

    private String userId;


     User(String name, String password, String hashedPassword, List<Ticket> ticketsBooks, String userId) {
         this.name = name;
         this.password = password;
         this.hashedPassword = hashedPassword;
         this.ticketsBooks = ticketsBooks;
         this.userId = userId;

     }

     public String getName() {
         return name;
     }
     public String getPassword() {
         return password;
     }
     public String getHashedPassword() {
         return hashedPassword;
     }
     public List<Ticket> getTicketsBooks() {
         return ticketsBooks;
     }
     public String getUserId() {
         return userId;
     }

     public void setName(String name) {
         this.name = name;
     }
     public void setPassword(String password) {
         this.password = password;
     }
     public void setHashedPassword(String hashedPassword) {
         this.hashedPassword = hashedPassword;
     }
     public void setTicketsBooks(List<Ticket> ticketsBooks) {
         this.ticketsBooks = ticketsBooks;
     }


}
