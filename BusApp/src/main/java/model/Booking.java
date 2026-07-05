package model;
public class Booking {
    private int id; private String passengerName,email,route,busNumber,travelDate; private double fare; private String status;
    public Booking(){}
    public Booking(String passengerName,String email,String route,String busNumber,double fare,String travelDate,String status){this.passengerName=passengerName;this.email=email;this.route=route;this.busNumber=busNumber;this.fare=fare;this.travelDate=travelDate;this.status=status;}
    public int getId(){return id;} public void setId(int i){this.id=i;}
    public String getPassengerName(){return passengerName;} public void setPassengerName(String p){this.passengerName=p;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getRoute(){return route;} public void setRoute(String r){this.route=r;}
    public String getBusNumber(){return busNumber;} public void setBusNumber(String b){this.busNumber=b;}
    public double getFare(){return fare;} public void setFare(double f){this.fare=f;}
    public String getTravelDate(){return travelDate;} public void setTravelDate(String d){this.travelDate=d;}
    public String getStatus(){return status;} public void setStatus(String s){this.status=s;}
}
