public class ChickenRabbitSolver {
    public static void main(String[] args) {
        int totalHeads = 40;
        int totalLegs = 100;
        
        for (int chicken = 0; chicken <= totalHeads; chicken++) {
            int rabbit = totalHeads - chicken;
            int calculatedLegs = chicken * 2 + rabbit * 4;
            
            if (calculatedLegs == totalLegs) {
                System.out.println("鸡的数量：" + chicken + " 只");
                System.out.println("兔的数量：" + rabbit + " 只");
                break;
            }
        }
    }
}