import java.util.ArrayList;
import java.util.Scanner;

public class Main{
public static void main(String[] args){
    ArrayList<Job> jobs=new ArrayList<>();
      ArrayList <Applicantdetails>applications =new ArrayList<>();
     Scanner sc=new Scanner(System.in );
        JobProvider jobProvider = new JobProvider();
        Applicant applicant= new Applicant();
     while(true){
System.out.println("welcome to job portal");
System.out.println("enter an option");
System.out.println("1==>job provider");
System.out.println("2==>job seeker");
System.out.println("3==>exit");
int choices=sc.nextInt();
 int option;     
switch(choices){
  
case 1:

    do{
        System.out.println("enter an option");
        System.out.println("1==> add job ");
         System.out.println("2==> view  job ");
          System.out.println("3==> applications ");
           System.out.println("4==> back");
           option=sc.nextInt();
           switch(option){
            case 1:
                  jobProvider.addJob(jobs, sc);
                    break;
                    case 2:
                          jobProvider.viewJobs(jobs);  
                            break;
                            case 3:
                                jobProvider.ViewApplicants(applications);
                                 break;
                                  default:
                                  System.out.println("enter valid option ");
                        }
         } while (option!=4);
         break;
         case 2:
do{
    System.out.println("1==>view jobs");
                  System.out.println("2==>filter by year ");
                   System.out.println("3==> apply job");
                    System.out.println("4==> back");
                    option=sc.nextInt();
                    switch(option){
                        case 1:
                            jobProvider.viewJobs(jobs);
                            break;
                            case 2:
                           applicant.filterByYear(jobs,sc);
                            break;
                            case 3:
                                applicant.seekerApplications(applications,sc);
                                break;
                                default:
                                    System.out.println("enter valid choice");
                    }
} while(option!=4);
           break;
           case 3:
              System.out.println("Thank you");
              break;
              default:
                 System.out.println("enter a valid option");
}
     }
}
}
