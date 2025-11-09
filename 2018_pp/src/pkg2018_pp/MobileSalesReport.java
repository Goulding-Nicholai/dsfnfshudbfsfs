public class MobileSalesReport {
    public static void main(String[] args) {
        // Declaration and Population of Two-Dimensional Array
        String[] devices = {"iPhone 7", "Samsung S8", "Huawei Mate 10"};
        String[] months = {"JAN", "FEB", "MAR", "TOTAL"};
        
        // Sales data: [device][month] where month: 0=JAN, 1=FEB, 2=MAR, 3=TOTAL
        int[][] sales = {
            {30, 15, 35, 0},  // iPhone 7
            {20, 25, 30, 0},  // Samsung S8
            {25, 11, 32, 0}   // Huawei Mate 10
        };
        
        // Monthly totals: 0=JAN, 1=FEB, 2=MAR
        int[] monthlyTotals = {0, 0, 0};
        
        // Calculate device totals and monthly totals
        for (int i = 0; i < sales.length; i++) {
            int deviceTotal = 0;
            for (int j = 0; j < sales[i].length - 1; j++) {
                deviceTotal += sales[i][j];
                monthlyTotals[j] += sales[i][j];
            }
            sales[i][3] = deviceTotal; // Store device total in last column
        }
        
        // Print the report
        System.out.println("TOP CELL PHONE SALES REPORT - 2018");
        System.out.println("*******************************************************");
        
        // Print header
        System.out.printf("%-15s", "");
        for (String month : months) {
            System.out.printf("%-8s", month);
        }
        System.out.println();
        
        // Print device sales data
        for (int i = 0; i < devices.length; i++) {
            System.out.printf("%-15s", devices[i]);
            for (int j = 0; j < sales[i].length; j++) {
                System.out.printf("%-8d", sales[i][j]);
            }
            System.out.println();
        }
        
        System.out.println("*******************************************************");
        
        // Print monthly totals
        System.out.printf("%-15s", "MONTHLY TOTAL");
        for (int i = 0; i < monthlyTotals.length; i++) {
            System.out.printf("%-8d", monthlyTotals[i]);
        }
        System.out.println();
        
        System.out.println("*******************************************************");
    }
}