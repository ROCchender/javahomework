# javahomework
Java语言程序设计（第3版） (沈泽刚主编) 课后作业解答

## 项目简介
本仓库包含《Java语言程序设计（第3版）》（沈泽刚主编）教材中各章节的课后作业解答。每个作业都提供了完整的Java代码实现，并在本README中详细说明了解题思路。

## 目录结构

| 章节 | 文件夹 | 文件 | 作业内容 |
|------|--------|------|----------|
| 2.3 | 2.3/ | BMICalculator.java | 计算BMI指数 |
| 2.7 | 2.7/ | LoanCalculator.java | 贷款计算器 |
| 3.9 | 3.9/ | RockPaperScissors.java | 石头剪刀布游戏 |
| 3.15 | 3.15/ | ChickenRabbitSolver.java | 鸡兔同笼问题求解 |
| 3.18 | 3.18/ | PerfectNumberFinder.java | 完美数查找 |
| 4.4 | 4.4/ | Triangle.java | 三角形类实现 |
| 4.5 | 4.5/ | Stock.java | 股票类实现 |
| 5.16 | 5.16/ | LargestElementFinder.java | 数组最大元素查找 |
| 5.17 | 5.17/ | MagicSquareGenerator.java | 魔方阵生成器 |
| 6.3 | 6.3/ | ISBNValidator.java | ISBN验证器 |
| 6.13 | 6.13/ | CurrentDate.java | 当前日期显示 |
| 7.2 | 7.2/ | CylinderDemo.java | 圆柱体演示（继承与多态） |
| 8.1 | 8.1/ | Square.java | 正方形类实现（抽象类） |
| 8.6 | 8.6/ | ProgrammerDayCalculator.java | 程序员节计算器 |
| 9.3 | 9.3/ | LocalInnerClassDemo.java | 局部内部类演示 |
| 9.7 | 9.7/ | PlayingCardDemo.java | 扑克牌游戏演示 |
| 9.9 | 9.9/ | AuthorAnnotationDemo.java | 自定义注解演示 |
| 10.4-5 | 10.4～5 Lambda表达式/ | EmployeeAgeComparatorDemo.java<br>InterfaceStaticMethodDemo.java | Lambda表达式演示 |
| 10.7 | 10.7/ | Position.java | 职位类实现（接口） |
| 10.9 | 10.9/ | StringDescendingSorter.java | 字符串降序排序器 |
| 10.12 | 10.12/ | LambdaCalculatorDemo.java | Lambda计算器演示 |
| 11.1 | 11.1/ | Point.java | 点类实现（泛型） |
| 11.4 | 11.4/ | StringUpperCaseConverter.java | 字符串大写转换器 |
| 11.9 | 11.9/ | PriorityQueueDemo.java | 优先队列演示 |
| 11.11 | 11.11/ | FactorialStreamComparison.java | 阶乘计算（Stream与传统方式对比） |
| 12.5 | 12.5/ | ExceptionPropagationDemo_fixed.java | 异常传播演示 |
| 12.6 | 12.6/ | CustomExceptionDemo.java | 自定义异常演示 |
| 13.4 | 13.4/ | DataStreamDemo.java | 数据流演示 |
| 13.7 | 13.7/ | FileRenamer.java | 文件重命名工具 |
| 13.12 | 13.12/ | WordCounter.java | 单词计数器 |
| 17.1 | 17.1/ | RunnableLambdaDemo.java | Runnable接口（Lambda表达式实现） |
| 17.4 | 17.4/ | ThreadSynchronizationDemo.java | 线程同步演示（三种方式） |
| 17.6 | 17.6/ | WordFrequencyCalculator.java | 单词频率计算器（并发实现） |

## 解题思路详解

### 2.3 BMICalculator.java
- **解题思路**：实现BMI（Body Mass Index）指数计算，根据用户输入的体重（千克）和身高（米），使用公式BMI = 体重(kg) / 身高(m)的平方计算BMI值，并根据标准划分给出体重评估结果。
- **实现要点**：使用Scanner接收用户输入，进行基本的数学计算，使用条件语句进行结果分类。

### 2.7 LoanCalculator.java
- **解题思路**：实现贷款计算器，根据用户输入的贷款金额、年利率和贷款年限，计算每月还款额和总还款额。
- **实现要点**：使用等额本息还款公式，处理浮点数计算，格式化输出结果。

### 3.9 RockPaperScissors.java
- **解题思路**：实现石头剪刀布游戏，玩家与电脑对战，随机生成电脑的选择，根据游戏规则判断胜负。
- **实现要点**：使用Random类生成随机数，使用条件语句判断游戏结果，实现游戏循环。

### 3.15 ChickenRabbitSolver.java
- **解题思路**：解决鸡兔同笼问题，根据总头数和总脚数，计算鸡和兔的数量。
- **实现要点**：使用数学方程组求解，处理可能的无解情况，验证结果的合理性。

### 3.18 PerfectNumberFinder.java
- **解题思路**：查找指定范围内的所有完美数（完全数），即所有真因子之和等于自身的数。
- **实现要点**：使用循环遍历可能的因子，计算因子和，判断是否为完美数。

### 4.4 Triangle.java
- **解题思路**：实现三角形类，包含三角形的基本属性（三边长）和方法（计算周长、面积、判断是否为三角形）。
- **实现要点**：使用构造方法初始化对象，实现getter和setter方法，使用海伦公式计算面积，验证三角形的有效性。

### 4.5 Stock.java
- **解题思路**：实现股票类，包含股票的基本属性（股票代码、名称、价格）和方法（获取价格变化百分比）。
- **实现要点**：使用构造方法初始化对象，实现getter和setter方法，计算价格变化百分比。

### 5.16 LargestElementFinder.java
- **解题思路**：查找数组中的最大元素及其位置。
- **实现要点**：使用循环遍历数组，比较元素大小，记录最大元素及其索引。

### 5.17 MagicSquareGenerator.java
- **解题思路**：生成奇数阶魔方阵（幻方），即每行、每列和对角线的和都相等的方阵。
- **实现要点**：使用Siamese方法（暹罗法）生成奇数阶魔方阵，验证生成的矩阵是否为有效的魔方阵。

### 6.3 ISBNValidator.java
- **解题思路**：验证ISBN-10号码的有效性，根据校验位规则进行验证。
- **实现要点**：处理输入格式，计算校验位，验证ISBN号码的有效性。

### 6.13 CurrentDate.java
- **解题思路**：显示当前日期和时间，使用Java的日期时间类。
- **实现要点**：使用Date类或Calendar类获取当前日期和时间，格式化输出结果。

### 7.2 CylinderDemo.java
- **解题思路**：演示面向对象的继承和多态特性，实现几何体类的层次结构，包括Shape、Circle、Rectangle、Triangle和Cylinder类。
- **实现要点**：使用继承创建类层次结构，使用抽象方法实现多态，计算各种几何体的面积和体积。

### 8.1 Square.java
- **解题思路**：实现抽象类和接口，创建正方形类。
- **实现要点**：定义抽象类，实现接口方法，使用继承和多态。

### 8.6 ProgrammerDayCalculator.java
- **解题思路**：计算每年的程序员节（第256天）的具体日期。
- **实现要点**：处理闰年和平年的不同情况，计算第256天的日期。

### 9.3 LocalInnerClassDemo.java
- **解题思路**：演示Java中局部内部类的定义和使用。
- **实现要点**：在方法内部定义内部类，访问外部类的变量，演示内部类的作用域。

### 9.7 PlayingCardDemo.java
- **解题思路**：实现扑克牌游戏的基本组件，包括牌、牌型、花色和牌组类。
- **实现要点**：使用枚举类表示花色和牌型，实现牌组的洗牌和发牌功能。

### 9.9 AuthorAnnotationDemo.java
- **解题思路**：演示自定义注解的定义和使用，创建@Author注解并应用到类上。
- **实现要点**：定义注解接口，使用元注解指定保留策略和适用目标，使用反射获取注解信息。

### 10.4-5 Lambda表达式
- **解题思路**：演示Lambda表达式的基本语法和用法，包括函数式接口的实现、排序和方法引用。
- **实现要点**：使用Lambda表达式简化代码，实现函数式接口，演示方法引用的使用。

### 10.7 Position.java
- **解题思路**：实现职位接口及其实现类，演示接口的定义和使用。
- **实现要点**：定义接口方法，实现接口，使用接口类型引用实现类对象。

### 10.9 StringDescendingSorter.java
- **解题思路**：实现字符串的降序排序，使用Comparator接口和Lambda表达式。
- **实现要点**：实现自定义比较器，使用Collections.sort方法进行排序。

### 10.12 LambdaCalculatorDemo.java
- **解题思路**：使用Lambda表达式实现简单的计算器功能，演示函数式编程的思想。
- **实现要点**：定义函数式接口，使用Lambda表达式实现不同的计算操作。

### 11.1 Point.java
- **解题思路**：实现泛型的点类，支持不同类型的坐标值。
- **实现要点**：使用泛型参数，实现getter和setter方法，重写toString方法。

### 11.4 StringUpperCaseConverter.java
- **解题思路**：将字符串列表转换为大写，使用Stream API。
- **实现要点**：使用Stream的map操作转换元素，使用collect方法收集结果。

### 11.9 PriorityQueueDemo.java
- **解题思路**：演示优先队列的使用，包括元素的添加、删除和遍历。
- **实现要点**：创建优先队列，添加元素，使用自定义比较器，遍历队列元素。

### 11.11 FactorialStreamComparison.java
- **解题思路**：比较使用Stream API和传统循环方式计算阶乘的效率和代码简洁性。
- **实现要点**：使用Stream的reduce操作计算阶乘，使用传统循环计算阶乘，比较两种方式的差异。

### 12.5 ExceptionPropagationDemo_fixed.java
- **解题思路**：演示Java中异常的传播机制，包括异常的抛出、捕获和处理。
- **实现要点**：定义可能抛出异常的方法，演示异常的向上传播，实现异常的捕获和处理。

### 12.6 CustomExceptionDemo.java
- **解题思路**：演示自定义异常的定义和使用，创建MyException类并在程序中使用。
- **实现要点**：继承Exception类创建自定义异常，实现构造方法和自定义方法，抛出和捕获自定义异常。

### 13.4 DataStreamDemo.java
- **解题思路**：演示Java中数据流的基本操作，包括数据的读写。
- **实现要点**：使用DataInputStream和DataOutputStream读写基本数据类型，处理文件I/O异常。

### 13.7 FileRenamer.java
- **解题思路**：实现文件重命名功能，支持批量重命名文件。
- **实现要点**：使用File类操作文件，实现文件重命名方法，处理可能的异常情况。

### 13.12 WordCounter.java
- **解题思路**：统计文本文件中的单词数量，包括总单词数、重复单词数和唯一单词数。
- **实现要点**：读取文本文件，分割文本为单词，使用集合存储单词，统计单词数量。

### 17.1 RunnableLambdaDemo.java
- **解题思路**：使用Lambda表达式实现Runnable接口，创建多线程程序。
- **实现要点**：使用Lambda表达式简化线程创建，演示线程的启动和执行，处理线程中断异常。

### 17.4 ThreadSynchronizationDemo.java
- **解题思路**：演示Java中三种线程同步方式：synchronized方法、synchronized块和Lock锁。
- **实现要点**：创建共享资源，实现三种同步方式，演示线程安全的操作。

### 17.6 WordFrequencyCalculator.java
- **解题思路**：使用并发编程计算单词在多个文件中出现的频率，使用Callable和Executor框架。
- **实现要点**：创建并发任务，使用线程池执行任务，收集和合并结果。

## 使用说明

1. 确保已安装Java Development Kit (JDK) 8或更高版本
2. 编译Java文件：`javac -encoding utf-8 文件名.java`
3. 运行程序：`java 类名`

## 注意事项

- 所有代码均使用UTF-8编码，编译时请指定编码参数
- 部分程序可能需要创建测试文件或输入数据
- 并发程序的运行结果可能因系统环境和线程调度而有所不同

## 许可证

本项目仅供学习和参考使用。
