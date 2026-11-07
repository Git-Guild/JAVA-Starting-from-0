//TODO: Take user input of a string and sort it in alphabetical order: WORLD->DLORW

void main(){
    IO.print("Enter your string to sort:");
    String str = IO.readln();
    
    char[] arr = str.toCharArray(); 

    // Bubble sort logic
    for (int i = 0; i < arr.length; i++) {
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[i] > arr[j]) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }

    // Convert the sorted character array back to a String
    String sortedStr = new String(arr);
    IO.println(sortedStr);
}

//! LIMITATIONS: Yuvrajy@#!UvRaJ326 -> !#236@JRUYaajruvvy (sorts symbols then numbers, then UPPERCASE and then lowercase letters)

//TODO: Make one where it automatically rejects non-alphabetic characters and no duplicates