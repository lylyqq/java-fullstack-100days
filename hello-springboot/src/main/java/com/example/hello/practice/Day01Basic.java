package com.example.hello.practice;


import java.util.ArrayList;

/**
 * Day 1 练习：类型、流程控制、数组、String
 * 规则：自己把 5 个 TODO 补完，跑 main 看输出。别抄答案。
 */
public class Day01Basic {

    public static void main(String[] args) {
        System.out.println("=== Day 1 练习 ===");

        // ---------- 练习 1：变量与类型 ----------
        // TODO 1: 声明 4 个变量并打印
        //   name: String = "李不为"
        //   age: int = 28
        //   height: double = 171.5
        //   working: boolean = true
        // 提示：System.out.println(name);
        // 在这写：
        String name = "李不为";
        int age = 28;
        double height = 171.5;
        boolean working = true;
        System.out.println("姓名："+name +",年龄："+ age+",身高："+height+",是否工作："+ working);

        // ---------- 练习 2：流程控制 ----------
        // TODO 2: 调用 grade() 方法，测几个分数
        // System.out.println(grade(95));  // 应该输出 A
        // 在这写（至少测 4 个分数，覆盖 A/B/C/E）：

        String a = grade(98);
        String b = grade(88);
        String c = grade(78);
        String d = grade(68);
        String e = grade(58);
        System.out.println("成绩分别是a:"+a+",b:"+b+",c:"+c+",d:"+d+",e:"+e);

        // ---------- 练习 3：数组遍历 ----------
        // TODO 3: 用 for 循环求最大值并打印
        // int[] nums = {3, 7, 2, 9, 5};
        // 写法提示：先假设 max = nums[0]，再从 i=1 遍历比较
        // 在这写：
        int[] nums = {3, 7, 2, 9, 5};
        int num = maxNum(nums);
        System.out.println("最大值是：" + num);
        // ---------- 练习 4：字符串处理 ----------
        // TODO 4: 用增强 for 遍历，打印包含 "Java" 的
        // String[] langs = {"Java", "JavaScript", "Vue", "Python"};
        // 增强 for 写法：for (String lang : langs) { ... }
        // 字符串包含：lang.contains("Java")
        // 在这写：
        String[] langs = {"Java", "JavaScript", "Vue", "Python"};
        ArrayList<String> arrList =  strFind(langs);
        System.out.println("包含java的字段有："+arrList);

        // ---------- 练习 5：方法调用 ----------
        // TODO 5: 调用 countEven() 打印偶数个数
        // int[] arr = {1, 2, 3, 4, 5, 6};
        // 在这写：
        int count = countEven(new int[]{1, 2, 3, 4, 5, 6});
        System.out.println("偶数个数是：" + count);
        System.out.println("=== 完成 ===");
    }

    /**
     * 练习 2：根据分数返回等级
     * 90+ -> A, 80-89 -> B, 70-79 -> C, 60-69 -> D, 其余 -> E
     */
    static String grade(int a) {
        if (a >= 90) {
            return "A";
        } else if (a >= 80) {
            return "B";
        } else if (a >= 70) {
            return "C";
        } else if (a >= 60) {
            return "D";
        } else {
            return "E";
        }
    }
    static int maxNum(int[] arr) {
       int num = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] > num){
                num = arr[i];
            }
        }
        return num;
    }

    static ArrayList<String> strFind(String[] arr) {
        ArrayList<String> nums = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i].contains("Java")){
                nums.add(arr[i]);
            }
        }
        return nums;
    }

    /**
     * 练习 5：返回数组里偶数的个数
     */
    static int countEven(int[] arr) {
        // TODO 5: 遍历数组，用 % 2 == 0 判断偶数，计数返回
        int num = 0;
        for (int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0){
                num ++;
            }
        }
        return num;
    }
}
