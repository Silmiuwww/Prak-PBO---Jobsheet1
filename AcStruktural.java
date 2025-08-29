public class AcStruktural{
    public static void main(String[] args)
    {
        String merk1, merk2, merk3, merk4, merk5, merk6, merk7, merk8, merk9, merk10;
        int suhu1, suhu2, suhu3, suhu4, suhu5, suhu6, suhu7, suhu8, suhu9, suhu10;
        boolean status1, status2, status3, status4, status5, status6, status7, status8, status9, status10;

        merk1 = "Panasonic"; 
        suhu1 = 24; 
        status1 = true;

        merk2 = "Daikin"; 
        suhu2 = 22; 
        status2 = false;

        merk3 = "Sharp"; 
        suhu3 = 25; 
        status3 = true;

        merk4 = "LG"; 
        suhu4 = 23; 
        status4 = true;

        merk5 = "Samsung"; 
        suhu5 = 21; 
        status5 = false;

        merk6 = "Mitsubishi"; 
        suhu6 = 24; 
        status6 = true;

        merk7 = "Toshiba"; 
        suhu7 = 26; 
        status7 = true;

        merk8 = "Polytron"; 
        suhu8 = 24; 
        status8 = false;

        merk9 = "Gree"; 
        suhu9 = 20; 
        status9 = true;

        merk10 = "Sharp"; 
        suhu10 = 23; 
        status10 = false;

        System.out.println("Merk: " + merk1); System.out.println("Suhu: " + suhu1 + "°C"); System.out.println("Status: " + (status1 ? "ON" : "OFF"));
        System.out.println("Merk: " + merk2); System.out.println("Suhu: " + suhu2 + "°C"); System.out.println("Status: " + (status2 ? "ON" : "OFF"));
        System.out.println("Merk: " + merk3); System.out.println("Suhu: " + suhu3 + "°C"); System.out.println("Status: " + (status3 ? "ON" : "OFF"));
        System.out.println("Merk: " + merk4); System.out.println("Suhu: " + suhu4 + "°C"); System.out.println("Status: " + (status4 ? "ON" : "OFF"));
        System.out.println("Merk: " + merk5); System.out.println("Suhu: " + suhu5 + "°C"); System.out.println("Status: " + (status5 ? "ON" : "OFF"));
        System.out.println("Merk: " + merk6); System.out.println("Suhu: " + suhu6 + "°C"); System.out.println("Status: " + (status6 ? "ON" : "OFF"));
        System.out.println("Merk: " + merk7); System.out.println("Suhu: " + suhu7 + "°C"); System.out.println("Status: " + (status7 ? "ON" : "OFF"));
        System.out.println("Merk: " + merk8); System.out.println("Suhu: " + suhu8 + "°C"); System.out.println("Status: " + (status8 ? "ON" : "OFF"));
        System.out.println("Merk: " + merk9); System.out.println("Suhu: " + suhu9 + "°C"); System.out.println("Status: " + (status9 ? "ON" : "OFF"));
        System.out.println("Merk: " + merk10); System.out.println("Suhu: " + suhu10 + "°C"); System.out.println("Status: " + (status10 ? "ON" : "OFF"));
    }

    public static int naikkanSuhu(int suhu, int increment)
    {
        suhu += increment;
        return suhu;
    }

    public static int turunkanSuhu(int suhu, int decrement)
    {
        suhu -= decrement;
        return suhu;
    }
}