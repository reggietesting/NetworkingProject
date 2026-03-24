import java.util.ArrayList;

public class olditeratio<T> {
    private int index = -1;
    private ArrayList<T> Data;

    public olditeratio(ArrayList<T> List) {
        Data = List;
    }

    public T next() {
        int SizeOf = Data.size();

        if (SizeOf <= 0) {
            return null;
        }

        if (index + 1 > SizeOf) {
            return Data.get(Data.size() - 1);
        }
        ;

        index += 1;

        return Data.get(index);
    }

    public T back() {
        int SizeOf = Data.size();

        if (SizeOf <= 0) {
            return null;
        }
        ;

        if (index - 1 < 0) {
            return Data.get(0);
        }
        ;

        index -= 1;

        return Data.get(index);
    }

    public T remove() {
        if (index == -1) {
            return null;
        }

        if (Data.size() <= 0) {
            return null;
        }
        ;

        T toRemove = Data.get(index);
        Data.remove(index);
        index--;
        return toRemove;
    }
}