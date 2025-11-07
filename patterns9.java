class Main {
    public static void main(String[] args) {
        int lines = 5;
        int space = 4;
        int stars = 1;
        for(int i=1;i<=lines;i++){
            for(int j=1;j<=space;j++){
                System.out.print("-");
            }
            
            for(int k=1;k<=stars;k++){
                if(i==1 || i==lines || k==1 || k==stars){
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            for(int j=1;j<=space;j++){
                System.out.print("-");
            }
            stars=stars+2;
            space--;
            System.out.println();
        }
    }}
