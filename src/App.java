public class App {
    public static void main(String[] args) throws Exception {
        int[] num = new int[10];
        
        System.out.println("Introduce 10 números:");
        
        for(int i = 0; i < 10; i++){
            num[i] = Integer.parseInt(System.console().readLine());
        }

        int max = num[0];
        int min = num[0];

        for(int i = 0; i < 10; i++){
            if (num[i] > max) max = num[i];
            if (num[i] < min) min = num[i];
        }

        System.out.println("Resultado: ");

        for(int i = 0; i < 10; i++){
            System.out.print(num[i]);

            if (num[i] == max) {
                System.out.print("El número máximo es: " + max);
            }
            if (num[i] == min) {
                System.out.print("El número mínimo es: " + min);
            }

            System.out.println();
        }
    }
}
