import java.util.Scanner;
public class crc{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
// Take the size of the data
System.out.print("Enter the size of the data array: ");
int size = scan.nextInt();
// Make the data array
int data[] = new int[size];
// Fill the data array
System.out.println("Enter data bits one by one: ");
for (int i = 0; i < size; i++) {
System.out.print("Enter bit " + (i + 1) + ": "); // (i + 1) will show the position starting from 1
data[i] = scan.nextInt();
}
// Take the size of the divisor
System.out.print("Enter the size of the divisor array: ");
int div_size = scan.nextInt();
// Declare the divisor array
int divisor[] = new int[div_size];
System.out.println("Enter divisor bits one by one: ");
for (int i = 0; i < div_size; i++) {
System.out.print("Enter bit " + (i + 1) + ": ");
divisor[i] = scan.nextInt();
}
// Divide data with divisor to get remainder (CRC)
int rem[] = divideDataWithDivisor(data, divisor);
// Print the remainder
System.out.print("Remainder: ");
for (int i = 0; i < rem.length - 1; i++) {
System.out.print(rem[i]);
}
System.out.println();
// Print the CRC code
System.out.println("Generated CRC code is: ");
for (int i = 0; i < data.length; i++) {
System.out.print(data[i]); // print the data
}
for (int i = 0; i < rem.length - 1; i++) {
System.out.print(rem[i]);//print the remainder
}
System.out.println();
// Check the receiv data for errors
int sentData[] = new int[data.length + rem.length - 1];
System.out.println("Enter received data bits (" + sentData.length + " bits): ");
for (int i = 0; i < sentData.length; i++) {
System.out.print("Enter bit " + (i + 1) + ": ");
sentData[i] = scan.nextInt();
}
// Check received data
receiveData(sentData, divisor);
scan.close();
} // main method ends here
// Method to divide data with divisor and return the remainder
static int[] divideDataWithDivisor(int oldData[], int divisor[]) {
int rem[] = new int[divisor.length];
int data[] = new int[oldData.length + divisor.length];
System.arraycopy(oldData, 0, data, 0, oldData.length);
System.arraycopy(data, 0, rem, 0, divisor.length);
for (int i = 0; i < oldData.length; i++) {
if (rem[0] == 1) {
for (int j = 1; j < divisor.length; j++) {
rem[j - 1] = exorOperation(rem[j], divisor[j]);
}
}
else {
for (int j = 1; j < divisor.length; j++) {
rem[j - 1] = exorOperation(rem[j], 0);
}
}
rem[divisor.length - 1] = data[i + divisor.length];
}
return rem;
}
// Method to perform XOR operation
static int exorOperation(int x, int y) {
return (x == y) ? 0 : 1;
}
// Receiver side check
static void receiveData(int data[], int divisor[]) {
int rem[] = divideDataWithDivisor(data, divisor);
for (int i = 0; i < rem.length; i++) {
if (rem[i] != 0) {
System.out.println("Corrupted data received!");
return;
}
}
System.out.println("Data received without any error.");
}
}