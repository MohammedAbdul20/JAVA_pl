import java.util.Scanner;
public class search {
    public static void main(String[] args) {
        int [] numbers = {4,7,2,1,6,8,3};
        int target = 3;
        for(int i =0 ; i< numbers.length; i++){
            if(numbers[i] == target){
                System.out.println("the element at the index "+ i);
            }
        }
        
        String [] foods = {"pizza", "hamburger", "wada","dosa"};
        Scanner scanner = new Scanner(System.in);
        String target1 ;
        boolean isFound = false;
        
        System.out.print("Enter an element to search for: ");
        target1 = scanner.nextLine();

        for(int i = 0; i < foods.length; i++){
            if(foods[i].equals(target1)){
                System.out.print("The element is found at "+ i);
                isFound = true;
                break;
            }
        } 
        if(!isFound){
            System.out.println("we couldn't find the target");
        }
    }
}
