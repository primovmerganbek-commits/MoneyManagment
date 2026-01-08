package controller;

import entity.KrimChiqim;
import enums.Status;
import service.MainService;

import java.util.Scanner;

public class MainController {
    Scanner scannerNum = new Scanner(System.in);
    Scanner scannerStr = new Scanner(System.in);
    private MainService mainService = new MainService();

    public void start() {
        while (true) {
            System.out.println("""
                    1.Kirim qoshish
                    2.Chiqim qoshish
                    3.Krimlar royxati
                    4.Chiqimlar royxati
                    5.Jami Krim
                    6.Jami Chqim
                    7.Holatim
                    0.exit
                    """);
            int choose = getInt("Enter menu num");
            switch (choose) {
                case 1 -> {
                    krimQoshish();
                }
                case 2 -> {
                    chiqimQoshish();
                }
                case 3 -> {
                    KrimlarRoyxati();
                }
                case 4 -> {
                    ChqimlarRoyxati();
                }
                case 5 -> {
                    jamiKrim();

                }
                case 6 -> {
                 jamiChqim();
                }
                case 7->{
                    holatim();
                }
                case 0 -> {
                    return;
                }
            }

        }

    }

    private void holatim() {

        System.out.println("Holatim:"+mainService.Holatim());
    }

    private void jamiKrim() {
        KrimlarRoyxati();
        double sum=mainService.JamiKrim();
        System.out.println("Jami krim:"+sum);
    }
    private void jamiChqim() {
        ChqimlarRoyxati();
        double sum=mainService.JamiChqim();
        System.out.println("Jami chqim:"+sum);
    }

    private void ChqimlarRoyxati() {
        KrimChiqim[] array1 = mainService.getList(Status.CHIQIM);
        for (KrimChiqim krimChiqim : array1) {
            System.out.println(krimChiqim);
        }

    }

    private void KrimlarRoyxati() {
        KrimChiqim[] array1 = mainService.getList(Status.KIRIM);
        for (KrimChiqim krimChiqim : array1) {
            System.out.println(krimChiqim);
        }
    }

    private void krimQoshish() {
        String title = getStr("Enter title");
        double amount = getDouble("Enter amount");

        boolean res = mainService.krimQoshish(title, amount, Status.KIRIM);


        if (res) {
            System.out.println("Kirim qoshildi!");
        } else {
            System.out.println("Memory finished,bye 👋👋!");
        }

    }

    private void chiqimQoshish() {
        String title = getStr("Enter title");
        double amount = getDouble("Enter amount");

        boolean res2 = mainService.krimQoshish(title, amount, Status.CHIQIM);

        if (res2) {
            System.out.println("Chiqim qoshildi 👏✅!");
        } else {
            System.out.println("Memory finished,Pro version buy ❌");
        }
    }

    public int getInt(String text) {
        System.out.print(text + ": ");
        return scannerNum.nextInt();
    }

    public double getDouble(String text) {
        System.out.print(text + ": ");
        return scannerNum.nextDouble();
    }

    public String getStr(String text) {
        System.out.print(text + ": ");
        return scannerStr.nextLine();
    }
}
