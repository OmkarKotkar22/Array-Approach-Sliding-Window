# Sliding Window Technique for Array Problems 🖼️

This repository contains a collection of Java implementations for array and string problems solved using the highly efficient **Sliding Window Technique (SW)**.

The Sliding Window is a useful pattern for solving problems involving contiguous subarrays or substrings, particularly when looking for a maximum/minimum value or count. It works by maintaining a "window" (a dynamic subarray or substring) that slides through the main array/string, avoiding the need to check every single subarray, which significantly reduces the time complexity, often achieving **O(n)**.

---

### 📂 Repository Contents

Each Java file demonstrates the application of the Sliding Window approach to a specific problem:

| File Name | Description | Key Window Type |
| :--- | :--- | :--- |
| `Check_Subarray_with_Given_Sum_Exists_S.java` | Checks if a subarray with a specific target sum exists. | **Variable-Size Window** |
| `First_Negative_No_in_k_SW.java` | Finds the first negative number in every window of size $K$. | **Fixed-Size Window** |
| `Longest_Substring_Without_Repeating_Ch...` | Finds the length of the longest substring that contains no repeating characters. | **Variable-Size Window** |
| `Max_Avg_of_Subarray_of_Size_K_SW.java` | Finds the maximum average of all contiguous subarrays of size $K$. | **Fixed-Size Window** |
| `Maximum_No_of_Vowels_in_Substring_SW...` | Finds the maximum number of vowels in a substring of a specific length. | **Fixed-Size Window** |
| `Maximum_Sum_Sub_Array_SW.java` | Finds the maximum sum of all contiguous subarrays of a specific size $K$. | **Fixed-Size Window** |
| `Minimum_Sum_Sub_Array_SW.java` | Finds the minimum sum of all contiguous subarrays of a specific size $K$. | **Fixed-Size Window** |
| `No_of_Subarray_Size_k_Avg_GT_Threshold...` | Counts the number of subarrays of size $K$ whose average is greater than a given threshold. | **Fixed-Size Window** |

---

### 💡 Why Use Sliding Window?

* **Optimized Performance:** Reduces time complexity from $O(n^2)$ (checking all possible subarrays) to **$O(n)$** (checking each element once).
* **Contiguous Data:** It is ideal for problems where you need to check properties within a continuous block of elements.

### 🚀 Getting Started

To run these Java examples:

1.  **Clone the repository:**
    ```bash
    git clone [Your Repository URL]
    ```
2.  **Navigate to the directory:**
    ```bash
    cd sliding-window-problems
    ```
3.  **Compile and Run** any `.java` file using a Java Development Kit (JDK):
    ```bash
    javac <FileName>.java
    java <FileName>
    ```

---

*Star ⭐️ the repository if you found this collection of Sliding Window implementations useful!*
