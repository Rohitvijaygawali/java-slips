/*Write a Program to print all Prime numbers in an array of ‘n’ elements. 
(use command line  arguments*/ 
class slip1q1{
    public static void main(String[] args){
        for(int i=0;i<args.length;i++){
                int n =Integer.parseInt(args[i]);
                if(n>1){
                    int j;
                    for(j=2;j<=n/2;j++){
                        if(n%j==0) break;
                    }
                    if(j>n/2) System.out.println(n+"");
                }
            }
    }
}