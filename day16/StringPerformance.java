package day16;

public class StringPerformance {

    public static void main(String[] args) {

        int n = 10000;

        // String
        long start = System.currentTimeMillis();

        String str = "";

        for(int i = 0; i < n; i++) {
            str += "a";
        }

        long end = System.currentTimeMillis();

        System.out.println("String Time = "
                + (end - start) + " ms");

        // StringBuilder
        start = System.currentTimeMillis();

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < n; i++) {
            sb.append("a");
        }

        end = System.currentTimeMillis();

        System.out.println("StringBuilder Time = "
                + (end - start) + " ms");

        // StringBuffer
        start = System.currentTimeMillis();

        StringBuffer sf = new StringBuffer();

        for(int i = 0; i < n; i++) {
            sf.append("a");
        }

        end = System.currentTimeMillis();

        System.out.println("StringBuffer Time = "
                + (end - start) + " ms");
    }
}