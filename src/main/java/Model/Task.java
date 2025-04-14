package Model;

public class Task implements Comparable<Task>{
    private int ID;
    private int arrivalTime;
    private int serviceTime;
    public Task(int ID, int arrivalTime, int serviceTime) {
        this.ID = ID;
        this.arrivalTime = arrivalTime;
        this.serviceTime = serviceTime;
    }
    public int getID() {
        return ID;
    }
    public int getArrivalTime() {
        return arrivalTime;
    }
    public void setServiceTime(int serviceTime) {
        this.serviceTime = serviceTime;
    }
    public int getServiceTime() {
        return serviceTime;
    }

    @Override
    public int compareTo(Task o) {
        if(this.arrivalTime > o.arrivalTime){
            return 1;
        }
        else if(this.arrivalTime < o.arrivalTime){
            return -1;
        }
        return 0;
    }

    public String toString()
    {
        return "("+ID+", "+arrivalTime+", "+serviceTime+")";
    }
}
