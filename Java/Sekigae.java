import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Sekigae {
    public static void main(String[] args) {
        // 写真と同じ向き。上がスクリーンです。
        // 最初の赤×の3席は「空席」。空席も一緒にシャッフルします。
        // 机がない場所だけは空文字にして、シャッフルから外します。
        String[][] seats = {
            {"1", "2", "3", "空席", "4", ""},
            {"5", "6", "7", "8", "9", "10"},
            {"11", "空席", "12", "13", "14", "15"}
        };
        //個人情報流出をさけるため名前を数字に変更しました。
        //空席は自主退行された方です。
        Scanner scanner = new Scanner(System.in);
        System.out.println("席替えプログラム（14人）");
        System.out.println("最初は現在の席を表示します。");
        showSeats(seats);

        while (true) {
            System.out.print("Enterで席替え / qを入力してEnterで終了：");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("q")) {
                break;
            }
            if (!input.isEmpty()) {
                System.out.println("そのままEnterを押すか、qを入力してください。");
                continue;
            }

            shuffleSeats(seats);
            System.out.println("\n席替えの結果です。");
            showSeats(seats);
        }

        System.out.println("終了しました。");
        scanner.close();
    }

    // 生徒の名前と空席3つを集め、全17席でランダムに並べ直します。
    static void shuffleSeats(String[][] seats) {
        ArrayList<String> students = new ArrayList<>();
        for (int row = 0; row < seats.length; row++) {
            for (int col = 0; col < seats[row].length; col++) {
                String name = seats[row][col];
                if (!name.isEmpty()) {
                    students.add(name);
                }
            }
        }

        // shuffleは、リストの順番をランダムに入れ替える命令です。
        Collections.shuffle(students);

        int number = 0;
        for (int row = 0; row < seats.length; row++) {
            for (int col = 0; col < seats[row].length; col++) {
                String name = seats[row][col];
                if (!name.isEmpty()) {
                    seats[row][col] = students.get(number);
                    number++;
                }
            }
        }
    }

    // 左右の机の間に通路を空けて、座席表を表示します。
    static void showSeats(String[][] seats) {
        System.out.println("\n　　　　　　　　【スクリーン】　　　【出入り口】");
        System.out.println("【講師席】\n");
        for (int row = 0; row < seats.length; row++) {
            for (int col = 0; col < seats[row].length; col++) {
                if (col == 3) {
                    System.out.print("　　");
                }
                String name = seats[row][col];
                if (name.isEmpty()) {
                    System.out.print("　　　　");
                } else {
                    System.out.print("[" + name);
                    for (int space = name.length(); space < 3; space++) {
                        System.out.print("　");
                    }
                    System.out.print("]");
                }
            }
            System.out.println("\n");
        }
        System.out.println("　　　　　　　　【サブ講師席】\n");
    }
}
