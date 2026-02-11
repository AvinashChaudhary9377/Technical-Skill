// question: given N array count no. of element having at least 1 element 
// greater than itself


public class CountElement {
    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5,6,7,8,9};
        int count = 0;
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < max) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}



// Pseudo code --


// START

// DECLARE array arr = {1, 2, 3, 4, 5, 6, 7, 8, 9}
// DECLARE count = 0
// DECLARE max = arr[0]

// FOR i = 1 TO length(arr) - 1
//     IF arr[i] > max THEN
//         max = arr[i]
//     END IF
// END FOR

// FOR i = 0 TO length(arr) - 1
//     IF arr[i] < max THEN
//         count = count + 1
//     END IF
// END FOR

// PRINT "Count = ", count

// END





// Algorithm--



// Start

// Initialize an array arr with given elements.

// Set count ← 0.

// Set max ← arr[0].

// Find maximum element:

// For i ← 1 to length(arr) − 1

// If arr[i] > max

// Set max ← arr[i]

// Count elements smaller than maximum:

// For i ← 0 to length(arr) − 1

// If arr[i] < max

// count ← count + 1

// Display value of count.

// Stop