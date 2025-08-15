public class FFGuestFaculty extends FFaculty
{
    private double perlecture;
    private int totaltime;
    public void setPerlecture(double c){
      perlecture=c;
    }
    public void setTotaltime(int s){
        totaltime=s;
    }
    public double getPerlecture(){
        return perlecture;
    }
    public int getTotaltime(){
        return totaltime;
    }
}
