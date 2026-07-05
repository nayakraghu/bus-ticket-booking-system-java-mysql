package main; import java.util.Scanner; import dao.*; import model.Booking;
public class BusApp {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);BookingDAO dao=new BookingDAO();UserDAO u=new UserDAO();
        System.out.println("===== Admin Login =====");System.out.print("Username: ");String user=sc.nextLine();System.out.print("Password: ");String pass=sc.nextLine();
        if(!u.login(user,pass)){System.out.println("Invalid");return;}System.out.println("Login Successful");
        while(true){
            System.out.println("\n===== Bus Ticket Booking System =====");
            System.out.println("1.Book Ticket\n2.View All\n3.Search by ID\n4.Search by Route\n5.Cancel Booking\n6.Delete Record\n7.Count Bookings\n8.Total Revenue\n9.Route Report\n10.Sort by Fare\n11.Exit");
            System.out.print("Choice: ");int ch=sc.nextInt();sc.nextLine();
            switch(ch){
                case 1:System.out.print("Passenger Name: ");String n=sc.nextLine();System.out.print("Email: ");String e=sc.nextLine();System.out.print("Route (e.g. Bangalore-Chennai): ");String r=sc.nextLine();System.out.print("Bus Number: ");String b=sc.nextLine();System.out.print("Fare: ");double f=sc.nextDouble();sc.nextLine();System.out.print("Travel Date: ");String d=sc.nextLine();System.out.print("Status (Confirmed/Pending): ");String st=sc.nextLine();System.out.println(dao.add(new Booking(n,e,r,b,f,d,st))?"Ticket Booked":"Failed");break;
                case 2:dao.viewAll();break;case 3:System.out.print("ID: ");dao.searchById(sc.nextInt());break;
                case 4:System.out.print("Route: ");dao.searchByRoute(sc.nextLine());break;
                case 5:System.out.print("ID: ");System.out.println(dao.cancelBooking(sc.nextInt())?"Booking Cancelled":"Failed");break;
                case 6:System.out.print("ID: ");System.out.println(dao.delete(sc.nextInt())?"Deleted":"Failed");break;
                case 7:dao.count();break;case 8:dao.totalRevenue();break;case 9:dao.routeReport();break;case 10:dao.sortByFare();break;
                case 11:System.out.println("Thank you!");return;default:System.out.println("Invalid");
            }
        }
    }
}
