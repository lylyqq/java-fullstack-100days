# Day 1 · Java 基础练习（12/21）

> 今日目标：类型、流程控制、数组、String——够用即可，别啃源码。
> 规则：**自己写，不抄**。写代码前先扫一眼下面的「JS → Java 对照」，卡住了再翻。

## JS → Java 速查（对照你熟悉的前端）

| 概念 | JavaScript / TypeScript | Java |
|---|---|---|
| 声明变量 | `let age = 28` / `const name = 'x'` | `int age = 28;` / `String name = "x";` |
| 类型 | 动态，运行时才定 | 静态，声明时必须写类型 |
| 字符串 | `'x'` 或 `"x"` | 只能 `"x"`（单引号是字符 `char`） |
| 数组 | `let arr = [1,2,3]` | `int[] arr = {1,2,3};` |
| 数组长度 | `arr.length` | `arr.length`（属性，不是方法） |
| 打印 | `console.log(x)` | `System.out.println(x);` |
| if 判断 | `if (x > 0) {...}` | `if (x > 0) {...}`（一样） |
| for 循环 | `for (let i=0;i<n;i++)` | `for (int i=0;i<n;i++)`（一样） |
| 增强 for | `for (let x of arr)` | `for (int x : arr)` |
| 字符串包含 | `s.includes('a')` | `s.contains("a")` |
| 方法 | `function f(a) { return a; }` | `static int f(int a) { return a; }` |
| **方法写在哪** | 函数里可以再定义函数（闭包），随便套 | **方法只能定义在类里，和 `main` 平级；`main` 里只能放语句，不能放方法定义** |

## 今日练习（写在 `practice/Day01Basic.java`）

打开 `src/main/java/com/example/hello/practice/Day01Basic.java`，把 5 个 TODO 补完，跑 `main` 看输出。

### 练习 1 · 变量与类型
声明 4 个变量并打印：姓名（String）、年龄（int）、身高（double，171.5）、是否在职（boolean）。
**对照**：`const name='李不为'; const age=28; const height=171.5; const working=true;`

### 练习 2 · 流程控制
补全 `grade(int score)`：90+ 返回 "A"，80–89 "B"，70–79 "C"，60–69 "D"，其余 "E"。
**对照**：`if/else if/else`，跟 JS 一模一样。

### 练习 3 · 数组遍历
用 **for 循环** 求 `int[] nums = {3,7,2,9,5}` 的最大值并打印。
**对照**：JS 里 `Math.max(...nums)`，Java 这里要求手写循环，别用 `Arrays.stream`（现阶段先理解循环）。

### 练习 4 · 字符串处理
用 **增强 for** 遍历 `String[] langs = {"Java","JavaScript","Vue","Python"}`，打印出包含 "Java" 的。
**对照**：JS 里 `langs.filter(x => x.includes('Java'))`。

### 练习 5 · 方法调用
补全 `countEven(int[] arr)`：返回数组里偶数的个数，在 main 里调用并打印。
**对照**：JS 里 `arr.filter(n => n % 2 === 0).length`。

## 完成后交作业

把 **控制台输出截图/文字 + 你的 Day01Basic.java 代码** 发给我，我会指出：
- 哪里写得像 Java（好习惯）
- 哪里还带着 JS 思维的坑（比如单引号、类型省略）

## 今日铁律自查

- [ ] 这 5 道题是我自己写的，不是照抄答案
- [ ] 每一行的作用我能讲清楚
- [ ] 方法都写在类里、和 `main` 平级（没有把方法套进 `main`）
- [ ] 跑通后 commit 一次：`git commit -am "day1: java basics practice"`

## 今日踩坑记录（JS 思维 → Java 写法）

| 踩的坑 | 错误写法 | 正确写法 |
|---|---|---|
| TS 冒号声明 | `name: String = "x"` | `String name = "x";` |
| `println` 逗号传多个参数 | `println("a", x, "b", y)` | `println("a" + x + "b" + y)`，用 `+` 拼 |
| 变量名前后不一致 | 声明 `working` 却用 `work` | 两边写同一个名字 |
| `return` 带类型 / 单引号 | `return String 'A'` | `return "A";` |
| 方法写进 `main` 里 | `main(){ grade(){...} }` | 方法平铺在类里，和 `main` 平级 |
| 数组当 JS 数组 push | `String nums[] = {}; nums.push(x);` | Java 数组定长，创建后不能加元素；要动态增删用 `ArrayList.add()` |
| 直接打印数组 | `println("..." + arrList)` | `println(Arrays.toString(arrList))`，否则打印的是地址 `[Ljava.lang.String;@xxx` |
