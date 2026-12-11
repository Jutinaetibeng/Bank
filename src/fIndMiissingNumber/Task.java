package fIndMiissingNumber;

public class Task {
    public int findMissingNumber(int[] array) {
        int counter = 0;
        for (int count = 0; count < array.length; count++) {
            if (array[count]+1 != array[count+1]){
                counter = array[count]+1;
                return counter;
            }

        }

        return counter;
    }

    public int[] findDuplicates(int[] array) {
        int counter = 0;
        for (int count = 0; count < array.length; count++) {
            for (int index = count + 1; index < array.length; index++) {
                if (array[count] == array[index]) {
                    counter++;
                }
            }
        }
        int[] store = new int[counter];
        int place = 0;

        for (int count = 0; count < array.length; count++) {
            for (int index = count + 1; index < array.length; index++) {
                if (array[count] == array[index]) {
                    store[place] = array[count];
                    place++;
                }
            }
        }

        return store;
    }
}