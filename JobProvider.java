import java.util.Scanner;
import java.util.ArrayList;
public class JobProvider {
    public void addJob(ArrayList<Job> jobs,Scanner sc){
System.out.println("enter job id");
int id=sc.nextInt();
System.out.println("enter job role");
String role=sc.nextLine();
System.out.println("enter salary in LPA");
int salary=sc.nextInt();
System.out.println("enter job skil;");
String skill=sc.nextLine();
System.out.println("enter company");
String company=sc.nextLine();
System.out.println("enter year");
int year=sc.nextInt();
jobs.add(new Job(id,role,salary,skill,company,year));
System.out.println("job added successfully");
System.out.println("------------------------------");
    }
    public void viewJobs(ArrayList<Job> jobs){
        if(jobs.isEmpty()){
            System.out.println("no jobs");
        }
        for(Job j:jobs){
           j.viewJob();
        }
    }
    public void ViewApplicants(ArrayList<Applicantdetails>applications){
        for(Applicantdetails ap:applications){
  ap.viewApplicantdetails();
        }
        if(applications.isEmpty()){
            System.out.println("no applications");
            System.out.println("------------------------------");
        }
}
}
