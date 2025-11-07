class Main {
    public static void main(String[] args) {
        int lines=5;
        int stars=5;
        int space=0;
        for(int i=1;i<=lines*2-1;i++){
            for(int k=1;k<=stars;k++){
                System.out.print("*");
            }
            for(int j=1;j<=space;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=space;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=stars;k++){
                System.out.print("*");
            }
            if(i<5){
            stars--;
            space++;
            }
            else{
                stars++;
                space--;
            }
            System.out.println();
        }
    }
}