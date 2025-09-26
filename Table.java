public class Table {
    
    private int[][] data;
    private int rows;
    private int cols;
    
    public Table(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.data = new int[rows][cols];
    }
    
    public int getValue(int row, int col) {
        return data[row][col];
    }
    
    public void setValue(int row, int col, int value) {
        data[row][col] = value;
    }
    
    public int rows() {
        return rows;
    }
    
    public int cols() {
        return cols;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(data[i][j]);
                if (j < cols - 1) sb.append("\t");
            }
            if (i < rows - 1) sb.append("\n");
        }
        return sb.toString();
    }
    
    public double average() {
        if (rows == 0 || cols == 0) return 0.0;
        
        long sum = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum += data[i][j];
            }
        }
        return (double) sum / (rows * cols);
    }
    
    public static void main(String[] args) {
        // Простой тест
        Table table = new Table(2, 2);
        table.setValue(0, 0, 1);
        table.setValue(0, 1, 2);
        table.setValue(1, 0, 3);
        table.setValue(1, 1, 4);
        
        System.out.println("Таблица:");
        System.out.println(table.toString());
        System.out.println("Среднее: " + table.average());
        System.out.println("Строк: " + table.rows());
        System.out.println("Столбцов: " + table.cols());
    }
}
