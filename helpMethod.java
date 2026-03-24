import java.util.Random;
import java.util.*;

public class helpMethod {
    public static int[] nReverse(int[] primaryList, int group) {
        int[] listNew = new int[primaryList.length];

        int[] reversedList = new int[primaryList.length];
        int[] occupiedIndexes = new int[primaryList.length];

        //first sort, then reverse og.

        int groupIndex = 0;

        for (int i = 0; i < primaryList.length; i++) {
            int foundItem = primaryList[i];

            if (foundItem == group) {
                groupIndex = i;
                break;
            }
        }

        System.out.println(String.valueOf(groupIndex) + "Ababababababab");

        for (int i = 0; i < primaryList.length; i++) {
            if (i <= groupIndex) {
                listNew[i] = primaryList[i];
            }
        }

        int storedIndex = 0;

        for (int i = groupIndex; i >= 0; i--) {
            reversedList[storedIndex] = listNew[i];
            storedIndex++;
        };

        storedIndex--;

        System.out.println();
        System.out.println(String.valueOf(storedIndex) + "hwattt");

        if (groupIndex + 1 <= primaryList.length-1) {
            for (int i = groupIndex; i < primaryList.length; i++) {
                reversedList[storedIndex] = primaryList[i];
                storedIndex++;
            }
        }

        return reversedList;
    }


    public static void main(String[] args) {
        int[] oldList = new int[10];

        for (int i = 0; i < oldList.length; i++) {
            oldList[i] = (int) (Math.random() * 20);
        }
        
        System.out.println("BEFORE:");
        for (int i = 0; i < oldList.length; i++) {
            System.out.print(String.valueOf(oldList[i]) + ", ");
        }

        oldList = nReverse(oldList, 2);

        System.out.println("AFTER:");

        for (int i = 0; i < oldList.length; i++) {
            System.out.print(String.valueOf(oldList[i]) + ", ");
        }
    }
}