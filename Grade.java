import java.util.*;
class Grade{
    public static void main(String[] args) {
        int sum=0;
        String result;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no of subjects");
        int num=sc.nextInt();
        int marks[]=new int[num];
        System.out.println("enter the marks of "+num+" subjects.press enter to give marks for another subjets");
        for (int i=0;i<num;i++){
            marks[i]=sc.nextInt();

        }
        for (int j=0;j<num;j++){
            sum=sum+marks[j];
        }
        int p=sum/num;
        System.out.println("your percentage is "+p);
        if(p>=95){
            result="you scored grade A";
        }
        else if(p>=90&&p<95){
            result="grade B";
        }
        else if(p>=80&&p<90){
            result="grade C";
        }
        else{
            result="PASS!!";
        }
        System.out.println(result);
    }

}