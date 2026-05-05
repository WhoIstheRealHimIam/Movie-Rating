import java.util.Scanner;

public class rating {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        System.out.print("eEnter a name of a movie: ");
        String movieName = sn.nextLine();
        System.out.print("Enter a rating for the movie (1-5): ");
        int rating = sn.nextInt();

        switch(rating) {
            case 1:
                System.out.println("You rated " + movieName + " as 1 star. Its not a good movie.");
                break;
            case 2:
                System.out.println("You rated " + movieName + " as 2 stars. Its decent.");
                break;
            case 3:
                System.out.println("You rated " + movieName + " as 3 stars. Not bad.");
                break;
            case 4:
                System.out.println("You rated " + movieName + " as 4 stars. Great choice.");
                break;
            case 5:
                System.out.println("You rated " + movieName + " as 5 stars. Excellent movie!");
                break;
            default:
                System.out.println("Invalid rating.");

                sn.close();
        }
        

    }
}