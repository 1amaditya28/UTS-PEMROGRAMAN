import java.util.Scanner;

public class tempatparkir {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int angka = 1;
        String ulangi;
        
        
            System.out.println("=== Kendaraan ke- " + angka + "===");
            System.out.println("Jenis Kendaraan (1=Motor / 2=Mobil): ");
            int jenisKendaraan1 = Integer.parseInt(scanner.nextLine());
            System.out.println("Lama Parkir: ");
            int lamaparkir = Integer.parseInt(scanner.nextLine());
            String namaKendaraan = "Tidak Valid";
            int tarifPerJam = 2000;
            int biayaParkir1 = 5000;

             if (jenisKendaraan1 == 1) {
            namaKendaraan = "Motor";
            tarifPerJam = tarifPerJam * lamaparkir;
            biayaParkir1 = tarifPerJam;
             } else if (jenisKendaraan1 == 2) {
            namaKendaraan = "Mobil";
            tarifPerJam = biayaParkir1 * lamaparkir ;
            biayaParkir1 = tarifPerJam;
            } else {
            System.out.println("\n[!] Jenis kendaraan tidak valid.");
             }
        
            System.out.println("==============================");
            System.out.println("     PARKIR KAMPUS UISI        ");
            System.out.println("==============================");
            System.out.println("Jenis (1=Motor, 2=Mobil) : " + namaKendaraan);
            System.out.println("Lama parkir (jam) :" +  lamaparkir     );
            System.out.println("Biaya Parkir Kendaraan : " + biayaParkir1);
            System.out.println("Apakah ada kendaraan lagi ? (Yes/No): ");
            ulangi = scanner.nextLine();
            

        
            while  (ulangi.equalsIgnoreCase("Yes")) ;
        
        
        scanner.close();
    }   

}


    

