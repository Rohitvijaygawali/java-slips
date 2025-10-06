/* Define  a  class  CricketPlayer  (name,no_of_innings,no_of_times_notout,  totatruns,  bat_avg). 
Create  an  array  of  n  player  objects  .Calculate  the  batting  average  for  each  player  using  static 
method avg(). Define a static sort method which sorts the array on the basis of average. Display 
the player details in sorted order. */

import java.util.*;

public class cricketplayer{
    String name ;
    int no_of_innings;
    int no_of_times_notout;
    int totatruns;
    int bat_avg;
    cricketplayer(String name , int no_of_innings,int no_of_times_notout,int totatruns ){
        this.name=name;
        this.no_of_innings=no_of_innings;
        this.no_of_times_notout=no_of_times_notout;
        this.totatruns=totatruns;
        int out=ining-notout;
        float avg= run/out;
    }

    static void sort(cricketplayer arr[]){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i].avg < arr[j],avg){
                    cricketplayer temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
    }


}

pubic class slip2q2{

    public static void main(String args[]){
        System.out.println("Enter the number of data");
        int n=sc.nextInt();
        cricketplayer arr[]=new cricketplayer[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the name ining ,notout and runs ");
            String name =sc.next();
            int ining=sc.nextInt();
            int notout=sc.nextInt();
            int run=sc.nextInt();
            arr[i]=new cricketplayer(name,ining,notout,run);
        }
    }

}

