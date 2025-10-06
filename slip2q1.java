/* Write a program to read the First Name and Last Name of a person, his weight and height using 
command line arguments. Calculate the BMI Index which is defined as the individual's body mass 
divided by the square of their height. 
(Hint : BMI = Wts. In kgs / (ht)2)  */



class slip2q1{
    public static void main(String args[]){
        String fname =args[0];
        String lname=args[1];
        double w =Double.parseDouble(args[2]);
        double h =Double.parseDouble(args[3]);

        double bmi=w/(h*h);

        System.out.println("Name: " + fname + " " + lname);
        System.out.println("Weight: " + w + " kg");
        System.out.println("Height: " + h + " m");
        System.out.printf("BMI: %.2f\n", bmi);
        


    }
}