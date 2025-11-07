public static void main(String[] args) {
        int lines=5;
        int stars=9;
        int space=0;
        for(int i=1;i<=lines*2-1;i++){
            for(int j=0;j<=space;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=stars;k++){
                System.out.print("*");
            }
            if(i<5){
            space++;
            stars=stars-2;
            }
            else{
               space--;
               stars=stars+2;
            }
            System.out.println();
        }
    }
}