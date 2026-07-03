public class Main {
    public static void main(String... args){
        for(int i = 1; i < 10000; i++ ){
            // i=1 pocinje od 1 , i<10000 dok ne dode do 10000, i++ dodaje se 1
            int tisucica = 0;
            int stotica = 0;
            int desetica = 0;
            int jedinica = 0;
            //

            tisucica =  i/1000;
            stotica =  (i%1000) / 100;
            desetica =  (i%100) / 10;
            jedinica = i %10;

            int BZ = (int) Math.log10(i) + 1;

            double v = Math.pow(tisucica, BZ) + Math.pow(stotica, BZ) + Math.pow(desetica, BZ) + Math.pow(jedinica, BZ);
            int arm = (int) v;

            if (arm == i) {
                System.out.println(i);
            }

        }
    }
}

