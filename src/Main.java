import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("NARUTO GAME NINJA");
        System.out.println("VOCÊ AGORA SERA O NARUTO");
        System.out.println("APARTE G PARA COMEÇAR");
        String comecar = sc.nextLine();
        String comecarGrande = comecar.toUpperCase(); comecar.charAt(0);

        if (comecarGrande.equals("G")) {
            System.out.println("Você e u naruto!!");
        }
        FaseUm.FaseGenin(sc);
    }
}
class FaseUm {
    public static void FaseGenin(Scanner sc) {
        System.out.println("Você tera que passar da sua primeira fase");
        System.out.println("A primeira fase sera a prova genin");
        System.out.println("Aperte G Para iniciar");
        String ComecarProva = sc.nextLine();
        String ComecarProvaGRNADI = ComecarProva.toUpperCase(); ComecarProva.charAt(0);
        ProvaGeninFaseUm Aluno = new ProvaGeninFaseUm();
        if (ComecarProvaGRNADI.equals("G")) {
            System.out.println("Digite seu nome");
            String nomealuno = sc.nextLine();
            System.out.println("Digite sua Idade");
            int idadealuno = sc.nextInt();
            System.out.println("Digite seu Clan");
            String clanaluno = sc.nextLine();
            Aluno.nome = nomealuno;
            Aluno.idade = idadealuno;
            Aluno.clan = clanaluno;
        }
        if (Aluno == null) {
            System.out.println("Prencha suas informaçoes. <APERTE G PARA RECOMEÇAR>");
            String recomeco = sc.nextLine();
            if (recomeco.equals("G")) {
                Main.main(new String[]{"recomeçando"});
            }
        }
        }
    }

