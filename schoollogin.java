import java.util.*;
class schoollogin
{
    public static void school()
    {
        Scanner sc=new Scanner(System.in);
        String name[]={"M.C.Kejriwal Vidyapeeth,Liluah","Agrasain balika siksha sadan","La Martiniere for Boys", "Loudon Street", "La Martiniere for Girls", "Rawdon Street", "Salt Lake School", "Salt Lake City", "Calcutta International School", "Anandapur", "The Heritage School", "Madurdaha", "Modern High School for Girls", "Syed Amir Ali Avenue", "Loreto House", "Middleton Row", "Sri Aurobindo Institute of Education", "Salt Lake", "Gyan Bharati Vidyapith, Jorabagan", "Mahadevi Birla World Academy"};
        int l=name.length;
        for(int i=0;i<l;i++)
        {
            System.out.println((i+1)+" "+name[i]);
        }
        System.out.println("Enter School Number:");
        int a=sc.nextInt();
        
        System.out.println("Enter: \n1-Cyber Fraud\n2-Crisis Scenario\n3-Complain Against Teacher");
        Report ob=new Report();
        int ans=sc.nextInt();
        if(ans==1)
        {
            System.out.println();
            System.out.println();
            ob.Scamreport();
        }
        else if(ans==2)
        {
            System.out.println();
            System.out.println();
            ob.fire();
        }
        else if(ans==3)
        {
            System.out.println();
            System.out.println();
            ob.teachercomplain();
        }
        else
        {
            System.out.println("Wrong Input");
        }
        System.out.println();
        System.out.println();
        System.out.println();
        
        Mental ob1=new Mental();
        try
        {
            ob1.mentalstate();
        }
        catch (java.io.IOException ioe)
        {
            ioe.printStackTrace();
        }
    }
    
}