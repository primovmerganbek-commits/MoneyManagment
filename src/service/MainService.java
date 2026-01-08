package service;

import entity.KrimChiqim;
import enums.Status;

public class MainService {

    private KrimChiqim[] array = new KrimChiqim[10];

    private int krimCount = 0;
    private int chqimCount = 0;


    public boolean krimQoshish(String title, double amount, Status status) {
        KrimChiqim krimChiqim = new KrimChiqim(title, amount, status);
        for (int i = 0; i < array.length; i++) {
            if (array[i] == null) {
                if (status.equals(Status.CHIQIM)) {
                    chqimCount++;
                } else {
                    krimCount++;
                }
                array[i] = krimChiqim;
                return true;
            }
        }
        return false;
    }

    public KrimChiqim[] getList(Status status) {

        if (status.equals(Status.KIRIM)) {
            KrimChiqim[] array3 = new KrimChiqim[krimCount];
            int index = 0;
            for (KrimChiqim krimChiqim : this.array) {
                if (krimChiqim != null && krimChiqim.getStatus().equals(Status.KIRIM)) {
                    array3[index++] = krimChiqim;
                }
            }
            return array3;
        }

        KrimChiqim[] array3 = new KrimChiqim[chqimCount];
        int index = 0;
        for (KrimChiqim krimChiqim : this.array) {
            if (krimChiqim != null && krimChiqim.getStatus().equals(Status.CHIQIM)) {
                array3[index++] = krimChiqim;
            }
        }
        return array3;
    }

    public double JamiKrim() {
        double sum = 0;
        for (KrimChiqim kch : array) {
            if (kch != null && kch.getStatus().equals(Status.KIRIM)) {
                sum += kch.getAmount();
            }
        }
        return sum;
    }
    public double JamiChqim() {
        double sum = 0;
        for (KrimChiqim kch : array) {
            if (kch != null && kch.getStatus().equals(Status.CHIQIM)) {
                sum += kch.getAmount();
            }
        }
        return sum;
    }

    public double Holatim() {
        return JamiKrim()-JamiChqim();
    }
}
