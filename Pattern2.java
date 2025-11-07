class Main {
    public static void main(String[] args) {
        int lines = 5;
        for(int i=1;i<=lines;i++){
            //outer loop used for no of iterations
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}