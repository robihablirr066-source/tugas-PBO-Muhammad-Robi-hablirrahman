package Company;

import Akademis.MataKuliah;


public class Main {
    public static void main(String[] args){
        Mahasiswa.nama = "muhammad robi hablirrohman";
        Mahasiswa.npm ="2410010418";
        Mahasiswa.ipk =3.70;
        Mahasiswa.semester =4;
        
        System.out.println("Mahasiswa");
        System.out.println("Nama    :"+ Mahasiswa.nama);
        System.out.println("Npm     :"+ Mahasiswa.npm);
        System.out.println("semester:"+ Mahasiswa.semester);
        System.out.println("ipk     :"+ Mahasiswa.ipk);
        
        MataKuliah.kodeMk = "PBO101";
        MataKuliah.namaMk = "PBO";
      
        System.out.println("\n mata kuliah");
        System.out.println("Kode MK : " + MataKuliah.kodeMk);
        System.out.println("Nama MK : " + MataKuliah.namaMk);
        
    
        
    }
}
