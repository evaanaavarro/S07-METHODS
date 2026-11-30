void altausuari(){
    System.out.println("Et dono la alta");
}
void baixausuari(){
    System.out.println("Et dono la baixa");
}
void main() {
    System.out.println("Tria opció");
    Scanner input = new Scanner(System.in);
    int opcio = input.nextInt();

    switch (opcio){
        case 1:
            altausuari();
            break;

        case 2:
            baixausuari();
            break;


    }
}