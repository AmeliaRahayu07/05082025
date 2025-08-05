import java.util.Scanner;

public class BelanjaBarangAmel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nama Barang 1: ");
        String nama = input.nextLine(); 
        System.out.println("Harga Barang 1");
        Double harga = input.nextDouble(); 
        System.out.println("Masukkan Nama Barang 2");
        String Nama = input.next();
        System.out.println("Harga Barang 2");
        double Harga = input.nextDouble();

        System.out.println("===============");
        System.out.println("Barang 1"+nama);
        System.out.println("Barang 2"+nama);
    }
}
