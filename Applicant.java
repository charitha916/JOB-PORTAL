import java.util.ArrayList;
import java.util.Scanner;

public class Applicant {
public void seekerApplications(ArrayList<Applicantdetails> applications,Scanner sc){
       System.out.println("enter name");
       String name=sc.nextLine();
        System.out.println("enter phoneno");
       long phoneno=sc.nextLong();
        System.out.println("enter email");
       String email=sc.nextLine();
        System.out.println("enter passedout");
       int passedout=sc.nextInt();
        System.out.println("enter cgpa");
       double cgpa=sc.nextDouble();
        System.out.println("enter job id");
       int jobid=sc.nextInt();
       applications.add(new Applicantdetails(name,phoneno,email,passedout,cgpa,jobid));
      System.out.println("job applied successfully");
      System.out.println("------------------------------");
}
    public void filterByYear(ArrayList<Job>jobs,Scanner sc){
        System.out.println("enter year to filter");
        int year=sc.nextInt();
        boolean found=false;
        for(Job j:jobs){
            if(year==j.getyear()){
                j.viewJob();
                found=true;
 }
        }
        if(found==false){
            System.out.println("jobs not found....");
            System.out.println("------------------------------");
        }
    }
}
