package DesignPrinciples.DIP.model;

public class TaxCalculator {
    private Logger logger;

    public TaxCalculator(Logger logger){
        this.logger=logger;
    }

    public void performTask(String taskName) throws Exception {
        try{
            System.out.println("Performing task: "+taskName);
            logger.log("Task started: "+taskName);
        } catch (Exception e) {
            System.out.println("DB connection failed !!");
            System.out.println("Performing task in Backup Logger...");
            Logger logger1=new FileLogger();
            logger1.log("Task Started: "+taskName);
        }
    }
}
