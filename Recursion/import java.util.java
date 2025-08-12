import java.util.ArrayList;
import java.util.List;

public class PascalsTriangle {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        if (numRows == 0) {
            return triangle;
        }

        triangle.add(List.of(1));

        for (int i = 1; i < numRows; i++) {
            List<Integer> currentRow = new ArrayList<>();
            currentRow.add(1);

            for (int j = 1; j < i; j++) {
                currentRow.add(triangle.get(i - 1).get(j - 1) + triangle.get(i - 1).get(j));
            }

            currentRow.add(1);
            triangle.add(currentRow);
        }

        return triangle;
    }
}