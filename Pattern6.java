class Main {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int lines=5;
        int stars=1;
        int space=4;
        for(int i=1;i<=lines*2-1;i++){
            for(int j=1;j<=stars;j++){
                    System.out.print("*");
            }
            for(int k=0;k<=space;k++){
                System.out.print(" ");
            }
            
            if(i<5){
              stars++;
              space--;  
            }
            else{
               stars--;
               space++; 
            }
            
            System.out.println();
        }
    }
}