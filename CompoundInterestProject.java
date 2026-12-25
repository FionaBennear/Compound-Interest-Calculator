import java.io.*;
import java.io.IOException;

class CompoundInterestProject
{
    static String getInput(String s) 
    {
        String input = null;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        if(s!=null&&s.length()>0)
        {
            System.out.print(s+" :: ");
        }
        else
        {
            System.out.print("Enter a string :: ");
        }
        boolean check = false;
        while(check == false)
        {
            try
            {
                input = br.readLine();
                check = true;
            }
            catch(IOException e)
            {
                System.out.println("Unable to read input");
            }
        }
        return input;
    }
    
    static double doubleInput(String s)
    {
        double input = 0;
        boolean check = false;
        while(check == false)
        {
           try
            {
                input = Double.parseDouble(getInput(s));
                check = true;
            }
            catch(NumberFormatException e)
            {
                System.out.println("Not a Number");
            } 
        }
        return input;
    }
    
    
    public static void main(String args[])
    {
        //Gather Info
        double C=-1, P=-1,r=-1,t=-1,f=-1;
        boolean pCheck = false;
        while(pCheck == false)
        {
            P = doubleInput("Enter Principal");
            if(P<0)
            {
                System.out.println("Principal Cannot Be Negative");
            }
            else
            {
                pCheck = true;
            }
        }
        boolean rCheck = false;
        while(rCheck == false)
        {
          r = doubleInput("Enter Annual Interest Rate(as a percentage not a decimal, for example 5% would be 5 not .05)");
            if(r < 0)
            {
                System.out.println("Invalid Interest Rate");
            }  
            else
            {
                rCheck = true;
            }
        }
        r=r/100.0;
        boolean cCheck = false;
        while(cCheck == false)
        {
            C = doubleInput("Enter Monthly Contribution");
            if(C<0)
            {
                System.out.println("Invalid Contribution Entry");
            }
            else
            {
                cCheck = true;
            }
        }
        boolean tCheck = false;
        while(tCheck == false)
        {
          t= doubleInput("Enter Time in Years");
            if(t < 0)
            {
                System.out.println("Time Cannot Be Negative");
            }  
            else if(t%1!=0)
            {
                System.out.println("Please Enter Whole Number");
            }
            else
            {
                tCheck = true;
            }
        }
        System.out.println("Pick one of the frequencies");
        System.out.println("1. Daily");
        System.out.println("2. Monthly");
        System.out.println("3. Quarterly");
        System.out.println("4. Annually");
        boolean fCheck = false;
        while(fCheck == false)
        {
            f = doubleInput("Enter the number 1, 2, 3, or 4");
            if(f == 1||f == 2||f ==3||f ==4)
            {
                fCheck=true;
            }
            else
            {
                System.out.println("Invalid Frequency Entry");
            }
        }
        
        //calculate output values
        double i, finalBalance, totalContributed, totalInterest;
        if(f==1)
        {
            i=(Math.pow((1.0+(r/365.0)),(365.0/12.0)))-1.0;
        }
        else if(f==2)
        {
            i=(Math.pow((1.0+(r/12.0)),1.0))-1.0;
        }
        else if(f==3)
        {
            i=(Math.pow((1.0+(r/4.0)),(4.0/12.0)))-1.0;
        }
        else if(f==4)
        {
            i=(Math.pow((1.0+r),(1.0/12.0)))-1.0;
        }
        else
        {
            i = -1.0;
        }
        if(r==0)
        {
            finalBalance = P+(12*t)*C;
        }
        else
        {
            finalBalance = P*(Math.pow(1.0+i,12.0*t)) + (C/i)*(Math.pow((1.0+i),12.0*t)-1.0);
        }
        totalContributed = P +(12*t)*C;
        totalInterest = finalBalance - totalContributed;
        
        //print the main calculations
        System.out.println();
        System.out.println("Final Balance :: ");
        System.out.println("$"+(Math.round(finalBalance*100)/100.0));
        System.out.println("Total principal and contributions :: $"+(Math.round(totalContributed*100)/100.0)+"   Interest earned :: $"+(Math.round(totalInterest*100)/100.0));
        
        //print yearly calculations
        double jContributed, jBalance;
        System.out.println("Year          Total Contributed          Balance");
        for(int j = 0;j<=t;j++)
        {
            jContributed = P +(12*j)*C;
            jContributed = Math.round(jContributed*100)/100.0;
            if(r==0)
            {
                jBalance = P +(12*j)*C;
            }
            else
            {
                jBalance = P*(Math.pow(1.0+i,12.0*j)) + (C/i)*(Math.pow((1.0+i),12.0*j)-1.0);
            }
            jBalance = Math.round(jBalance*100)/100.0;
            System.out.println(j+"             $"+jContributed+"                    $"+jBalance);
        }
    }
}