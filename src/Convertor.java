public class Convertor {
    static int C;
    static int F;
    static String temp;
    static String date;
    public static void Calculate (int C ,int day) {
        F = (C * 9 / 5) + 32 ;
        if (F>50) {
           temp = "hot";

        } else {
          temp = "cool";
        }

        switch (day) {
            case 1:
                date = "Monday";
                break;
            case 2:
                date = "Tuesday";
                break;
            case 3:
                date = "Wednesday";
                break;
            case 4:
                date = "Thursday";
                break;
            case 5:
                date = "Friday";
                break;
            case 6:
                date = "Saturday";
                break;
            case 7:
                date = "Sunday";
                break;
            default:
                date = "Invalid day";
                break;
            
        }

        System.out.println("Today is "+ date + " and it's " + temp );


        
    }
    public static void main(String[]args) {
            Calculate(27,1);
    }

    } 