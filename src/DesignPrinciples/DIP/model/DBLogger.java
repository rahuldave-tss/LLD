package DesignPrinciples.DIP.model;

public class DBLogger implements Logger{

    private boolean fail;
    public DBLogger(boolean fail){
        this.fail=fail;
    }


    @Override
    public void log(String message) throws Exception {
        if(fail){
            throw new Exception("DB Connection Failed");
        }
        System.out.println("Logging to DB: "+message);
        System.out.println();
    }
}
