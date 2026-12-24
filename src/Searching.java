public class Searching {
    // Jumlah pemeriksaan elemen terhadap target dari pencarian terakhir
    public static long perbandingan = 0;

    static int linearSearch(int[] data, int target) {
        perbandingan = 0;
        for (int i = 0; i < data.length; i++) {
            perbandingan++;
            if (data[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Data WAJIB sudah urut ascending
    static int interpolationSearch(int[] data, int target) {
        perbandingan = 0;
        int low = 0;
        int high = data.length - 1;

        while (low <= high && target >= data[low] && target <= data[high]) {

            if (data[low] == data[high]) {
                perbandingan++;
                return data[low] == target ? low : -1;
            }

            int middle = low + (int) (((long) (target - data[low]) * (high - low))
                    / (data[high] - data[low]));

            perbandingan++;
            if (data[middle] == target) {
                return middle;
            } else if (data[middle] < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }
}
