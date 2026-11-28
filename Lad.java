import java.util.*;
public class Lad {
public static void main(String args[]){
Scanner sc =new Scanner(System.in);

System.out.println("Etner Row");
int m =sc.nextInt();
System.out.println("Enter col");
int n = sc.nextInt();
char grid[][] = new char[m][n];
for(int i=0; i<m; i++){
    for(int j=0; j<n; j++){
     char ch = sc.next().charAt(0);
       if(ch =='I' ||ch =='E' || ch =='B' || ch =='L' ){  
       grid[i][j] = ch;
       }else{
        System.out.print("Indvelid Index");
      

       }
      
      
    }
}

//print
for(int i=0; i<m; i++){
    for(int j=0; j<n; j++){
        System.out.print( grid[i][j] + " ");
    }
    System.out.println();

}

  }    
}
