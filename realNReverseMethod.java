import javax.lang.model.util.Elements.Origin;

public class realNReverseMethod {
    public static int[] nReverse(int[] OriginalList, int Goal) {
        int[] NewList = new int[OriginalList.length];
        int ReversedCount = 0;

        for (int i = 0; i < OriginalList.length; i++) {
            if (i%Goal != 0) {
                continue;
            }

            int[] TemporaryList = new int[Goal];
            int addedIndex = -1;
            
            for (int index = i+4; index >= i; index++) {
                if (index > OriginalList.length-1) {
                    continue;
                }
                addedIndex++;
                TemporaryList[addedIndex] = OriginalList[index];
            }

            boolean addedFinal = false;
            for (int ind = 0; ind < TemporaryList.length; ind++) {
                NewList[ReversedCount] = TemporaryList[ind];
                

                if (ind == TemporaryList.length-1) {
                   addedFinal = true;
                }else{
                    ReversedCount++;
                }
            }

            if (addedFinal) {
               //  ReversedCount--;
            }
        }

        return NewList;
    };

    public static void main(String[] args) {
        int[] baseList = new int[30];

        for (int i = 0; i < baseList.length; i++) {
            baseList[i] = (int) (Math.random() * 30);
        }

        System.out.println(baseList.toString());
        System.out.println();

        baseList = nReverse(baseList, 4);

        for (int i = 0; i <baseList.length; i++) {
            System.out.println(baseList.toString());
        }
    };
}