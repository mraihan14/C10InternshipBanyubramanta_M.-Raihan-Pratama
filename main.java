// Coder : M. Raihan Pratama
// Prtarungan Touma vs Megid
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int round=1;
        int menu;
        int hp_t=100,hp_m=100;
        int u_a=0,u_b=0,u_c=0;
        System.out.println(
        "NO || Buku            || Damage\n"+
        "--------------------------------\n"+
        " 1 || Wonder Almighty || 30\n"+
        " 2 || Primitive Dragon|| 20\n"+
        " 3 || Brave Dragon    || 10"
        );
        while (true){
            System.out.print("Pilih buku: ");
            menu=in.nextInt();
            String book="";
            int damage=-1;
            boolean valid=false;
            switch (menu){
                case 1:
                    book="Wonder Almighty";
                    damage=30;
                    if (u_a<2){
                        valid=true;
                        u_a+=1;
                    }
                    break;
                case 2:
                    book="Primitive Dragon";
                    damage=20;
                    if (u_b<2){
                        valid=true;
                        u_b+=1;
                    }
                    break;
                case 3:
                    book="Brave Dragon";
                    damage=10;
                    if (u_c<2){
                        valid=true;
                        u_c+=1;
                    }
                    break;
                default :
                    System.out.println("Buku Tidak Valid!");
            }
            if (damage==-1)continue;
            if (valid){
                hp_m-=damage;
                if (hp_m<=0){
                    System.out.printf("[Ronde %d] %s! Megid -%d (HP %d).\n", round,book,damage,hp_m);
                    break;
                } else {
                    hp_t-=20;
                    if (hp_t<=0){
                    System.out.printf("[Ronde %d] %s! Megid -%d (HP %d). Touma -20 (HP %d).\n",round,book,damage,hp_m,hp_t);    System.out.println("Touma gugur... GAME OVER");
                            return;
                    } else {
                        System.out.printf("[Ronde %d] %s! Megid -%d (HP %d). Touma -20 (HP %d).\n",round,book,damage,hp_m,hp_t);
                    }
                }
            } else {
                System.out.printf("Energi %s habis!\n",book);
                continue;
            }
            round+=1;
            
        }
        System.out.println("Mugid dikalahkan! RIDER KlCK");
        System.out.printf("Total ronde: %d | Sisa HP Touma: %d\n",round,hp_t);
    }
}
