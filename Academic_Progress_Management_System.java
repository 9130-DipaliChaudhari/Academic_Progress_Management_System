import java.util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

import java.io.*;

//  DONE
class StudyLog
{
    private LocalDate Date;
    private String Subject ;
    private double Duration;
    private String Description;

    public StudyLog(LocalDate a, String b, double c, String d)
    {
        this.Date = a;
        this.Subject = b;
        this.Duration = c;
        this.Description = d;
    }
    
    public LocalDate getDate()
    {
        return this.Date;
    }

    public String getSubject()
    {
        return this.Subject;
    }

    public double getDuration()
    {
        return this.Duration;
    }

    public String getDescription()
    {
        return this.Description;
    }

    public String getString()
    {
        return Date+ " | "+Subject+" | "+Duration+" | "+Description;
    }
}

//  DONE
class StudyTracker
{
    public ArrayList <StudyLog>Database = new ArrayList<StudyLog>();

    public void InsertLog()
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("______________________________________________________");
        System.out.println("---------Enter Valid Details of Your Study------------");
        System.out.println("______________________________________________________");

        LocalDate Dateobj = LocalDate.now();

        System.out.println("Please Enter the Name of Subject like C/C++/Python/Java");
        String sub = sobj.nextLine();

        System.out.println("Enter the Time of your study in Hours:");
        double dur = sobj.nextDouble();
        sobj.nextLine();

        System.out.println("Please provide the description of your study:");
        String desc = sobj.nextLine();

        StudyLog studyobj = new StudyLog(Dateobj, sub, dur, desc);

        Database.add(studyobj);

        System.out.println("StudyLog gets stored Successfully");
        System.out.println("______________________________________________________");
    }

    public void DisplayLog()
    {
        System.out.println("______________________________________________________");

        if(Database.isEmpty)
        {
            System.out.println("______________________________________________________");
            System.out.println("-----------------Nothing to Display---------------");
            System.out.println("______________________________________________________");
            return;
        }

        System.out.println("------------Log Report of Study Tracker---------------");
        System.out.println("______________________________________________________");

        for(StudyLog s : Database)
        {
            System.out.println(s);
        }

        System.out.println("______________________________________________________");
    }

    public void ExportCSV()
    {
        if(Database.isEmpty)
        {
            System.out.println("______________________________________________________");
            System.out.println("-----------------Nothing to Display---------------");
            System.out.println("______________________________________________________");
            return;
        }

        String FileName = "StudyTracker.csv";

        try(FileWriter fwobj = new FileWriter(FileName))
        {
            fwobj.write("Date,Subject,Duration,Description\n");

            for(StudyLog s : Database)
            {
                fwobj.write(s.getDate()+",",
                            s.getSubject().replace(","," ")+",",
                            s.getDuration()+",",
                            s.getDescription().replace(","," ")+"\n");
            }

            System.out.println("Data gets Exported to CSV Successfully : "+FileName);
        }
        catch(Exception eobj)
        {
            System.out.println("Exception Occured in CSV Handling");
        }

        public void SummaryByDate()
        {
            
            System.out.println("______________________________________________________");

            if(Database.isEmpty())
            {
                System.out.println("Nothing to Display");
                System.out.println("______________________________________________________");
                return;
            }

            System.out.println("-------Summary by Date From Study Tracker----------");
            System.out.println("______________________________________________________");

            TreeMap <LocalDate,Double>tobj = new TreeMap<LocalDate, Double>();

            LocalDate lobj = null;
            Double d = 0.0, old = 0.0;

            for(StudyLog sobj : Database)
            {
                s = sobj.getSubject();
                d = sobj.getDuration();

                if(tobj.containsKey(lobj))
                {
                    old = tobj.get(lobj);
                    tobj.put(lobj,d+old);
                }
                else
                {
                    tobj.put(lobj,d);
                }
            }

            //  Display the details as per subject
            for(LocalDate l : tobj.KeySet())
            {
                System.out.println("Subject : "+l+"Total Study Duration : "+tobj.get(l));
            }
        }

        public void SummaryBySubject()
        {
            System.out.println("______________________________________________________");

            if(Database.isEmpty())
            {
                System.out.println("Nothing to Display");
                System.out.println("______________________________________________________");
                return;
            }

            System.out.println("-------Summary by Subject From Study Tracker----------");
            System.out.println("______________________________________________________");

            TreeMap <String,Double>tobj = new TreeMap<String, Double>();

            String s = null;
            Double d = 0.0, old = 0.0;

            for(StudyLog sobj : Database)
            {
                s = sobj.getSubject();
                d = sobj.getDuration();

                if(tobj.containsKey(s))
                {
                    old = tobj.get(s);
                    tobj.put(s,d+old);
                }
                else
                {
                    tobj.put(s,d);
                }
            }

        }

        //  Display the details as per subject
        for(String str : tobj.KeySet())
        {
            System.out.println("Subject : "+str+"Total Study Duration : "+tobj.get(str));
        }
    }
}

class MarvellousStudyTracker
{
    public static void main(String A[]) 
    {
        Scanner sobj = new Scanner(System.in);
        StudyTracker stobj = new StudyTracker();

        System.out.println("______________________________________________________");
        System.out.println("----------------Welcome to Study Tracker--------------");
        System.out.println("______________________________________________________");        
    
        int iChoice = 0;

        do
        {
            System.out.println("Please select Appropriate Option");
            System.out.println("1: Insert New Study Logs");
            System.out.println("2: View All Study Logs");
            System.out.println("3: Export Study Log to CSV");
            System.out.println("4: Summary of Study Logs by Date");
            System.out.println("5: Summary of Study Logs by Subject");
            System.out.println("6: Application");

            iChoice = sobj.nextInt();

            switch(iChoice)
            {
                case 1: 
                    stobj.InsertLog();
                    break;

                case 2: 
                    stobj.DisplayLog();
                    break;

                case 3: 
                    stobj.ExportCSV();
                    break;

                case 4: 
                    stobj.SummaryByDate();
                    break;

                case 5: 
                    stobj.SummaryBySubject();
                    break;

                case 6:
                    System.out.println("______________________________________________________");
                    System.out.println("---------Thankvyou For Using Study Tracker------------");
                    System.out.println("______________________________________________________");
                    break;

                default:
                    System.out.println("Please Enter Valid Option");
                    break;
            }

        }while(iChoice != 6)     //End of Do-While loop
    }       //End of main
}       //  End of Starter class