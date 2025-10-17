import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("alege tipul documentului: PDF / WORD / EXCEL");
        String type = sc.nextLine().trim().toUpperCase();

        DocumentCreator creator;

        switch (type) {
            case "PDF":
                creator = new PdfCreator();
                break;
            case "WORD":
                creator = new WordCreator();
                break;
            case "EXCEL":
                creator = new ExcelCreator();
                break;
            default:
                System.out.println("optiune invalida!");
                return;
        }

        creator.export();
    }
}
