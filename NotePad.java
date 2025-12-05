import java.util.*;

public class NotePad{
    public static void main(String[] args){
        String myNote[]= new String [1000];
        Scanner s= new Scanner(System.in);

        System.out.println("Welcome To Your Notes!! ");
        System.out.println("Please enter your Name: :)");
         String user_name= s.nextLine();
        System.out.println("Hello " + user_name );

        int choice;
        int cont;

       do{
        System.out.println("Choose an option: ");
        System.out.println("1. Add Notes\n"+ "2. List Notes\n"+ "3. Delete Notes\n"+ "4. Search Note\n"+ "5. Exit");
        choice= s.nextInt();

        switch(choice) {
            case 1:{
                System.out.println("Let's add some Notes!");
                saveNotes(myNote);
                break;
          }
            case 2:{
            System.out.println("Here are your Notes for today "+ user_name+":");
            displayNotes(myNote, user_name);
            break;
            }
        
            case 3:{
                System.out.println("Let's delete some Notes!");
                deleteNotes(myNote);
                break;
            }
            case 4:{
                System.out.println("Let's search your Notes!");
                searchNotes(myNote);
                break;
            }
            case 5:{
                System.out.println("Exiting the NotePad. Goodbye " + user_name + "!");
                System.exit(0);
            }
       } 
    System.out.println("Do you want to come back to menu for a new feature "+ user_name+ "? (1 for Yes / 0 for No)");
    cont= s.nextInt();
    }while(cont==1);
}

    public static void displayNotes(String[] Notes, String user_name){
        System.out.println("Here are your Notes for today "+ user_name+":");

        for(int i=0; i< Notes.length; i++){
            if(Notes[i]==null){
                System.out.println("End of your Notes for today "+ user_name+ "!!");
                break;
            }
            System.out.println((i+1)+"."+Notes[i]);
        }
    }

    static int start=0;
    public static void saveNotes(String[] Notes){
        Scanner sc= new Scanner(System.in);
           
           for (int i=start; i< Notes.length; i++){
            System.out.println("Enter your Note: ");
            Notes[i]= sc.nextLine();

            System.out.println("Your Note is Saved Successfully!! " + " Do you want to add more notes? (yes/no)");    
            String moveon= sc.nextLine();

            if(moveon.equalsIgnoreCase("no")){
                start =i+1;
                break;
            }
            else{
                continue;
            }
       }
    }
       public static void deleteNotes(String[] Notes){

        Scanner st= new Scanner(System.in);
        
        System.out.println("Which note number would you like to delete?");
        int num= st.nextInt();

        if(num>0 && num<= Notes.length && Notes[num-1]!= null){
            String temp= Notes[num-1];

            if(num>1){
            for(int i= num-1; i< Notes.length-1; i++){
                Notes[i]= Notes[i+1];
            }
        }
      
        else if(num==1){
            Notes[num-1]= Notes[num];
            temp= Notes[Notes.length-1];
        }  
            System.out.println("Note number " + num + " has been deleted successfully.");
    }
         else {
            System.out.println("Invalid note number. Please try again.");
        }
    
       
    }
        public static void searchNotes(String[] Notes){

        Scanner str= new Scanner(System.in);
        
        System.out.println("Enter the keyword to search for: ");
        String keyword= str.nextLine();
        int count=0;
        for(int i =0; i<Notes.length; i++){
            if(Notes[i].contains(keyword)){
                System.out.println("Note found: " + Notes[i]+ " at position " + (i+1));
                break;
            } 
            count++;
        }
        if(count== Notes.length){
            System.out.println("No note found with the given keyword.");
        };
    }
    
}