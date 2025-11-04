import java.util.Scanner; public class stu {
public static void main(String[] args) { Scanner s = new Scanner(System.in);
System.out.print("Enter number of elements: "); int n = s.nextInt();
int[] a = new int[n]; int[] result = new int[n];
System.out.print("Enter the value of X: "); int x = s.nextInt(); System.out.println("Enter the numbers: "); for (int i = 0; i < n; i++) {
a[i] = s.nextInt();
}
int count = 0; int j = 0;
for (int i = 0; i < n; i++) { if (a[i] < x) {
result[j] = a[i]; j++;
count++;
}
}
System.out.println("Count = " + count); System.out.print("Numbers are = "); for (int i = 0; i < count; i++) {
System.out.print(result[i] + " ");
}
}
}
