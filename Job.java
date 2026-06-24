public class Job {
    private int id;
    private String role;
   private  int salary;
   private String skills;
     private String company;
      private int year;
     public  Job(int id,String role, int salary,String skills,String comapny,int year){
        this.id=id;
          this.role=role;
            this.salary=salary;
              this.skills=skills;
                this.company=company;
                this.year=year;
     }
     public void viewJob(){
        System.out.println("job id is " +this.id);
        System.out.println("job role is " +this.role);
         System.out.println("job salary(LPA) is " +this.salary);
          System.out.println("job skills required are" +this.skills);
           System.out.println("job company is " +this.company);
           System.out.println("job year is " +this.year);  
     }
     public int getyear(){
        return year;
     }
    }
    
    

