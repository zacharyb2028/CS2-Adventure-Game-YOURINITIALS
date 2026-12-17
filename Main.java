 import java.util.Scanner;
 public class Main 
 {
    public static void main(String []args) 
    {
       System.out.println("Starting a new adventure...\n");
       String command = ""; // stores the user's choices

       System.out.println("You wake up late at Zach's house. School starts in 20 minutes!");
       command = getCommand("Do you take the bus (b), walk (w), or Citi Bike (c)");

       if (command.equals("b")) {
         System.out.println("You get on the bus, but it's stuck in traffic");

         command = getCommand("Do you stay on (s), or get off (g)?");
         if(command.equals("s")) {
            System.out.println("You arrive to BWL 20 minutes late");
         }
         else if (command.equals("g")) {
            System.out.println("You arrive to BWL 10 minutes late");
         }
         else {
            System.out.println("Bad input. Press RUN to restart!");
         }
      
       }
       else if (command.equals("w")) {
         System.out.println("Your walking to BWL, but your shoe unties");

         command = getCommand("Do you tie it (y) or leave it be (n)?");
         if(command.equals("y")) {
            System.out.println("You arrive to BWL 1 minute late");
         }
         else if (command.equals("n")) {
            System.out.println("YOU WIN, you have arrived to BWL on-time");
         }
         else {
            System.out.println("Bad input. Press RUN to restart!");
         }
      }
         else if (command.equals("c")) {
            System.out.println("You are on your bike, and your tire flatens)");

            command = getCommand("Do you fix it (f), or ditch it (d)");
            if(command.equals("f")) {
               System.out.println("You arrive to BWL 1 hour late and extremely sweaty");
            }
            else if(command.equals("d")) {
               System.out.println("You arrive to BWL 10 minutes late and you injured your knee");
            }
            else {
               System.out.println("Bad input. Press RUN to restart!");
            }
         }
       else {
         System.out.println("Bad input. Press RUN to restart!");
      
       }
          
    } // END OF MAIN METHOD
    
    /** Method to prompt & process input for the next command
      * @param prompt to display to user, asks for specific input
      * @return user's input command as a lowercase String
    */
    public static String getCommand(String prompt) 
    {
       System.out.println("\n▶︎▶︎▶︎ " + prompt);
       Scanner scan = new Scanner(System.in);
       String command = scan.nextLine().toLowerCase();
       return command;
    } // END OF METHOD
 } // END OF CLASS
