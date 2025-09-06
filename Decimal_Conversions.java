import java.util.*;

class Decimal_Conversions {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("1. Binary to Decimal\n2. Decimal to Binary\n3. Binary to Hexadecimal\n4. Hexadecimal to Binary\n5. Octal to Dec\n6. Octal to Bin\n7. Decimal to Hexadecimal\n8. Decimal to Octal\nSelect option to practice: ");
        String choice = in.next();

        if (choice.equals("1")) {BinToDec();}
        if (choice.equals("2")) {DecToBin();}
        if (choice.equals("3")) {BinToHex();}
        if (choice.equals("4")) {HexToBin();}
        if (choice.equals("5")) {OctToBin();}
        if (choice.equals("6")) {OctToDec();}
        if (choice.equals("7")) {DecToHex();}
        if (choice.equals("8")) {DecToOct();}

        in.close();
    }

    public static void BinToDec() { 
    Scanner num = new Scanner(System.in);
    System.out.print("How many practice problems? ");
    int n = Integer.valueOf(num.next());
    
    System.out.println();

    String[] problems = new String[n];

    for (int i = 0; i < n; i++) {
        String b = "";
        for (int j = 0; j < 5; j++) {
            b += Integer.toString((((int)(Math.random() * (10 - 1 + 1)) + 1)) % 2);
            
        }
        
        problems[i] = b;
        System.out.println(problems[i]);
    }
    num.nextLine();

    System.out.println("\nclick enter for answers");
    num.nextLine();

    for (int i = 0; i < n; i++) {
        int ans = 0;
        for (int j = 0; j < 5; j++) {
            ans += (((Integer.valueOf(problems[i].charAt(j))-48)) * (Math.pow(2, (Math.abs(j-4)))));
        }
        System.out.println(ans);
    }
        num.close();
    }
    public static void DecToBin() {
        Scanner num = new Scanner(System.in);
        System.out.print("How many practice problems? ");
        int n = Integer.valueOf(num.next());
    
        System.out.println();

        int[] problems = new int[n];
         for (int i = 0; i < n; i++) {
            problems[i] = (((int)(Math.random() * (100 - 0 + 1)) + 0));
            System.out.println(problems[i]);
         }
         num.nextLine();

         System.out.print("click enter to get answers");
         num.nextLine();

         for (int i = 0; i < n; i++) {
            int dec = problems[i];
            String tempS = "";
            while (dec != 0) {
                int temp = dec % 2;

                dec /=2;
                tempS =(temp) + tempS;
            }
            System.out.println(tempS);
         }
        num.close();
    }
    public static void BinToHex() {
        Scanner num = new Scanner(System.in);
        System.out.print("How many practice problems? ");
        int n = Integer.valueOf(num.next());
    
        System.out.println();

        String[] problems = new String[n];

        for (int i = 0; i < n; i++) {
            String b = "1";
            int range = (int)(Math.random() * (6 - 1 + 1)) + 1;
            for (int j = 0; j < range; j++) {
                b += Integer.toString((((int)(Math.random() * (10 - 1 + 1)) + 1)) % 2);
            }
            
            problems[i] = b;
            System.out.println(problems[i]);
        }
        num.nextLine();

        System.out.println("\nclick enter for answers");
        num.nextLine();

        for (int i = 0; i < n; i++) {
            while (problems[i].length() % 4 != 0) {problems[i] = "0" + problems[i];}
        }

        for (int i = 0; i < n; i++) {
            String ans = "";
            for (int j = 0; j != problems[i].length()/3; j++) {
                int tempA;
                tempA = (Integer.valueOf(problems[i].charAt(j*4))-48) * 8
                + (Integer.valueOf(problems[i].charAt(j*4+1))-48) * 4
                + (Integer.valueOf(problems[i].charAt(j*4+2))-48) * 2
                + (Integer.valueOf(problems[i].charAt(j*4+3))-48) * 1;
                //System.out.print("\nTEST PRE: " + tempA); System.out.print("-=-TEST POST: " + convert(tempA) + "\n");
                ans += convert(tempA); 
            }
            System.out.println(ans);
        }
        num.close();
    }
    public static void HexToBin() {
        Scanner num = new Scanner(System.in);
        System.out.print("How many practice problems? ");
        int n = Integer.valueOf(num.next());
        num.nextLine();
        System.out.println();

        String[] problems = new String[n];

        for (int i = 0; i < n; i++) {
            String b = "";
            for (int j = 0; j < 3; j++) {
                b += Hconvert((int)(Math.random() * (16 - 0 + 0)) + 0);
            }
            problems[i] = b;
            System.out.println(problems[i]);
        }
        System.out.println("\nclick enter for answers");
        num.nextLine();

        for (int i = 0; i < n; i++) {
            String temp = "|";
            for (int j = 0; j < 3; j++) {
                temp += Lconvert(problems[i].charAt(j));
                temp += "|";
            }
            System.out.println(temp);
        }
        num.close();
    }
    public static void OctToBin() {
        Scanner num = new Scanner(System.in);
        System.out.print("How many practice problems? ");
        int n = Integer.valueOf(num.next());
        
        num.nextLine();

        System.out.println();

        String[] problems = new String[n];

        for (int i = 0; i < n; i++) {
            String b = "";
            for (int j = 0; j < 4; j++) {
                b += ((int)(Math.random() * (7 - 0 + 0)) + 0);
            }
            
            problems[i] = b;
            System.out.println(problems[i]);
        }

        System.out.println("\nclick enter for answers");
        num.nextLine();

        for (int i = 0; i < n; i++) {
            String temp = "|";
            for (int j = 0; j < 4; j++) {
                if (problems[i].charAt(j) != 0) {
                    temp += Lconvert(problems[i].charAt(j)).substring(1,4);
                    temp += "|";
                }
            }
            System.out.println(temp);
        }
        num.close();
    }
    public static void OctToDec() {
        Scanner num = new Scanner(System.in);
        System.out.print("How many practice problems? ");
        int n = Integer.valueOf(num.next());
        
        num.nextLine();

        System.out.println();

        int[] problems = new int[n];

        for (int i = 0; i < n; i++) {
            int b = 0;
            for (int j = 0; j < 3; j++) {
                b += ((int)(Math.random() * (7 - 0 + 0)) + 0)* Math.pow(10, j);
            }
            
            problems[i] = b;
            System.out.println(problems[i]);
        }

        System.out.println("\nclick enter for answers");
        num.nextLine();

        for (int i = 0; i < n; i++) {
            int sum = 0;
            int tempD = String.valueOf(problems[i]).length();
            for (int j = 0; j < tempD; j++) {
                sum += problems[i] % 10 * Math.pow(8, j);
                problems[i] /= 10;
                //sum += problems[i] / (int) (Math.pow(10, (String.valueOf(problems[i]).length()-1))) * Math.pow(8, Math.abs(j-(tempD-1)));
                //problems[i] -= (problems[i] / (int) (Math.pow(10, (String.valueOf(problems[i]).length()-1)))) * (int) (Math.pow(10, (String.valueOf(problems[i]).length()-1)));
            }
            System.out.println(sum);
        }
        num.close();
    }
    public static void DecToHex() {
        Scanner num = new Scanner(System.in);
        System.out.print("How many practice problems? ");
        int n = Integer.valueOf(num.next());
        
        System.out.println();

        String[] problems = new String[n];

        for (int i = 0; i < n; i++) {
            String b = "";
            for (int j = 0; j < 4; j++) {
                b += Integer.toString((((int)(Math.random() * (9 - 1 + 1)) + 1)));
                
            }
            
            problems[i] = b;
            System.out.println(problems[i]);
        }
        num.nextLine();

        System.out.println("\nclick enter for answers");
        num.nextLine();

        for (int i = 0; i < problems.length; i++) {
            int tempC = Integer.valueOf(problems[i]);
            String tempE = "";
            while (tempC != 0) {
                tempE = Hconvert(tempC % 16) + tempE; 
                tempC /= 16;
            }
            System.out.println(tempE);
        }
        num.close();
    }
    public static void DecToOct() {
        Scanner num = new Scanner(System.in);
        System.out.print("How many practice problems? ");
        int n = Integer.valueOf(num.next());
        
        System.out.println();

        String[] problems = new String[n];

        for (int i = 0; i < n; i++) {
            String b = "";
            for (int j = 0; j < 3; j++) {
                b += Integer.toString((((int)(Math.random() * (9 - 1 + 1)) + 1)));
                
            }
            
            problems[i] = b;
            System.out.println(problems[i]);
        }
        num.nextLine();

        System.out.println("\nclick enter for answers");
        num.nextLine();

        for (int i = 0; i < problems.length; i++) {
            int tempC = Integer.valueOf(problems[i]);
            String tempE = "";
            while (tempC != 0) {
                tempE = Hconvert(tempC % 8) + tempE; 
                tempC /= 8;
            }
            System.out.println(tempE);
        }
        num.close();
    }

    public static String convert(int num) {
        String x;

        switch (num) {
            case 1:
            x = "1";
            break;

            case 2:
            x = "2";
            break;

            case 3:
            x = "3";
            break;

            case 4:
            x = "4";
            break;

            case 5:
            x = "5";
            break;

            case 6:
            x = "6";
            break;

            case 7:
            x = "7";
            break;

            case 8:
            x = "8";
            break;

            case 9:
            x = "9";
            break;

            case 10:
            x = "A";
            break;

            case 11:
            x = "B";
            break;

            case 12:
            x = "C";
            break;

            case 13:
            x = "D";
            break;

            case 14:
            x = "E";
            break;

            case 15:
            x = "F";
            break;

            default:
            x = "0";
        }

        return x;
    }
    public static String Lconvert(char c) {
        switch (c) {
            
            case '1':
            return "0001";

            case '2':
            return "0010";

            case '3':
            return "0011";

            case '4':
            return "0100";

            case '5':
            return "0101";

            case '6':
            return "0110";

            case '7':
            return "0111";

            case '8':
            return "1000";

            case '9':
            return "1001";

            case 'A':
            return "1010";

            case 'B':
            return "1011";

            case 'C':
            return "1100";

            case 'D':
            return "1101";

            case 'E':
            return "1110";

            case 'F':
            return "1111";

            default:
            return "0000";
        }
    }
    public static String Hconvert(int n) {
        switch (n) {
            
            case 1:
            return "1";

            case 2:
            return "2";

            case 3:
            return "3";

            case 4:
            return "4";

            case 5:
            return "5";

            case 6:
            return "6";

            case 7:
            return "7";

            case 8:
            return "8";

            case 9:
            return "9";

            case 10:
            return "A";

            case 11:
            return "B";

            case 12:
            return "C";

            case 13:
            return "D";

            case 14:
            return "E";

            case 15:
            return "F";

            default:
            return "0";
        }
    }
}

