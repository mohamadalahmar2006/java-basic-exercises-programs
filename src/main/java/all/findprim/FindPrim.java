package all.findprim;




import java.util.Scanner;



public class FindPrim{

public static Scanner input=new Scanner(System.in);

public static void main(String [] args){
int firstLimit=0;
int lastLimit=0;
boolean isPrim=true;

while(true){
System.out.println("enter the first  limits");

if(input.hasNextInt()){

firstLimit =input.nextInt();
input.nextLine();

if(firstLimit<=1){System.out.println("enter a postive number >1"
        );}
else{
break;
}




}
else{System.out.println("wrong input please try again");input.nextLine();}


}



while(true){
System.out.println("enter the end  limits");

if(input.hasNextInt()){

lastLimit =input.nextInt();
input.nextLine();

if(lastLimit<=0){System.out.println("enter a postive number ");}
else if(lastLimit<=firstLimit){System.out.println("enter number bigger than first limit , fist limit is "+firstLimit+ ") ");}
else{
break;
}




}
else{System.out.println("wrong input please try again");input.nextLine();}


}


for(int j=firstLimit;j<=lastLimit;j++){
for(int i=2;i<(j);i++){

if(j%i==0){isPrim=false;break;}





}

if(isPrim)System.out.println(j);
isPrim=true;


}

}




}