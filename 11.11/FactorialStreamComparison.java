import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class FactorialStreamComparison {

    public static BigInteger calculateFactorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 1; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
    
    public static void main(String[] args) {
        System.out.println("=== 11.11 顺序流与并行流计算阶乘性能比较 ===");

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);

        int iterations = 10;
        
        System.out.println("计算的阶乘数：" + numbers);
        System.out.println("每次计算重复 " + iterations + " 次取平均值\n");
        
        // 1. 使用顺序流计算
        System.out.println("1. 使用顺序流计算阶乘：");
        long sequentialStartTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            final int iteration = i;
            numbers.stream()
                   .forEach(n -> {
                       BigInteger result = calculateFactorial(n);
                       if (iteration == 0) { 
                           System.out.println(n + "! = " + result);
                       }
                   });
        }
        
        long sequentialEndTime = System.nanoTime();
        long sequentialAverageTime = (sequentialEndTime - sequentialStartTime) / iterations;
        
        System.out.println("顺序流平均计算时间：" + sequentialAverageTime + " 纳秒");
        System.out.println("顺序流平均计算时间：" + TimeUnit.NANOSECONDS.toMillis(sequentialAverageTime) + " 毫秒\n");
        
        // 2. 使用并行流计算
        System.out.println("2. 使用并行流计算阶乘：");
        long parallelStartTime = System.nanoTime();
        
        for (int i = 0; i < iterations; i++) {
            final int iteration = i; 
            numbers.parallelStream()
                   .forEach(n -> {
                       BigInteger result = calculateFactorial(n);
                       if (iteration == 0) { 
                           System.out.println(n + "! = " + result);
                       }
                   });
        }
        
        long parallelEndTime = System.nanoTime();
        long parallelAverageTime = (parallelEndTime - parallelStartTime) / iterations;
        
        System.out.println("并行流平均计算时间：" + parallelAverageTime + " 纳秒");
        System.out.println("并行流平均计算时间：" + TimeUnit.NANOSECONDS.toMillis(parallelAverageTime) + " 毫秒\n");
        
        // 3. 直接使用并行流计算
        System.out.println("3. 更准确的性能测试（不输出中间结果）：");
        
        long seqTime = 0;
        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            numbers.stream()
                   .forEach(n -> calculateFactorial(n));
            long end = System.nanoTime();
            seqTime += (end - start);
        }
        long avgSeqTime = seqTime / iterations;

        long parTime = 0;
        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            numbers.parallelStream()
                   .forEach(n -> calculateFactorial(n));
            long end = System.nanoTime();
            parTime += (end - start);
        }
        long avgParTime = parTime / iterations;
        
        System.out.println("顺序流平均计算时间：" + avgSeqTime + " 纳秒（" + TimeUnit.NANOSECONDS.toMillis(avgSeqTime) + " 毫秒）");
        System.out.println("并行流平均计算时间：" + avgParTime + " 纳秒（" + TimeUnit.NANOSECONDS.toMillis(avgParTime) + " 毫秒）");
        
        // 4. 比较结果
        System.out.println("\n=== 性能比较结果 ===");
        if (avgParTime < avgSeqTime) {
            double improvement = (double)(avgSeqTime - avgParTime) / avgSeqTime * 100;
            System.out.printf("并行流比顺序流快 %.2f%%\n", improvement);
            System.out.println("使用并行流可以显著提高计算性能，特别是对于计算密集型任务。");
        } else if (avgParTime > avgSeqTime) {
            double slowdown = (double)(avgParTime - avgSeqTime) / avgSeqTime * 100;
            System.out.printf("顺序流比并行流快 %.2f%%\n", slowdown);
            System.out.println("对于小数据集，并行流的线程创建和管理开销可能超过其带来的性能提升。");
        } else {
            System.out.println("顺序流和并行流的计算时间相同。");
        }
        
        // 5. 增加更大的计算负载测试
        System.out.println("\n4. 增加计算负载测试（重复计算更多次）：");
        int heavyIterations = 100;

        long heavySeqTime = System.nanoTime();
        for (int i = 0; i < heavyIterations; i++) {
            numbers.stream()
                   .forEach(n -> calculateFactorial(n));
        }
        heavySeqTime = System.nanoTime() - heavySeqTime;

        long heavyParTime = System.nanoTime();
        for (int i = 0; i < heavyIterations; i++) {
            numbers.parallelStream()
                   .forEach(n -> calculateFactorial(n));
        }
        heavyParTime = System.nanoTime() - heavyParTime;
        
        System.out.println("重负载测试 - 顺序流总时间：" + heavySeqTime + " 纳秒（" + TimeUnit.NANOSECONDS.toMillis(heavySeqTime) + " 毫秒）");
        System.out.println("重负载测试 - 并行流总时间：" + heavyParTime + " 纳秒（" + TimeUnit.NANOSECONDS.toMillis(heavyParTime) + " 毫秒）");
        
        if (heavyParTime < heavySeqTime) {
            double improvement = (double)(heavySeqTime - heavyParTime) / heavySeqTime * 100;
            System.out.printf("重负载下，并行流比顺序流快 %.2f%%\n", improvement);
            System.out.println("结论：对于计算密集型任务和较大的计算负载，并行流通常比顺序流更高效。");
        } else {
            System.out.println("重负载下，顺序流仍然表现更好。");
            System.out.println("结论：在当前环境下，对于这些阶乘计算，顺序流更为高效。");
        }
    }
}