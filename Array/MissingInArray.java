class Solution {
    int missingNum(int arr[]) {

        long n = arr.length + 1; // total numbers including missing

        long total = n * (n + 1) / 2; // expected sum (use long)
        long sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i]; // actual sum
        }

        return (int)(total - sum); // cast back to int
    }
}