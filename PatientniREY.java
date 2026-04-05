public abstract class PatientniREY {
    protected String testName;   
    protected int testValue;     
    protected String sex;        

    public PatientniREY(String testName, int testValue, String sex) {
        this.testName = testName;
        this.testValue = testValue;
        this.sex = sex;
    }


    public abstract String getResult();

    @Override
    public String toString() {
        return testName + ": " + testValue + " → " + getResult();
    }
}