package sort;

import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.ThreadLocalRandom;

public class QuickSort1 {
    public static void main(String[] args) {
        ArrayList<Integer> ssss = new ArrayList<Integer>();
        for (int i = 0; i < 10; i++) {
            ssss.add(ThreadLocalRandom.current().nextInt(1000));
        }

        ArrayList<Integer> ssss2 = new ArrayList<Integer>(ssss);
        long currentTimeMillis = System.currentTimeMillis();
        sort(ssss2);
        System.out.println(ssss2);
        System.out.println("算法1速度：" + (System.currentTimeMillis() - currentTimeMillis));

        ArrayList<Integer> ssss3 = new ArrayList<Integer>(ssss);
        long currentTimeMillis2 = System.currentTimeMillis();
        sort2(ssss3);
        System.out.println(ssss3);
        System.out.println("算法2速度：" + (System.currentTimeMillis() - currentTimeMillis2));

        ArrayList<Integer> ssss4 = new ArrayList<Integer>(ssss);
        long currentTimeMillis3 = System.currentTimeMillis();
        sort3(ssss4);
        System.out.println(ssss4);
        System.out.println("算法3速度：" + (System.currentTimeMillis() - currentTimeMillis3));

        //检验
        for (int i = 0; i < ssss2.size() - 1; i++) {
            if (ssss2.get(i) > ssss2.get(i + 1)) {
                System.out.printf("算法1出错");
            }
        }
        for (int i = 0; i < ssss3.size() - 1; i++) {
            if (ssss3.get(i) > ssss3.get(i + 1)) {
                System.out.printf("算法2出错");
                break;
            }
        }

        for (int i = 0; i < ssss4.size() - 1; i++) {
            if (ssss4.get(i) > ssss4.get(i + 1)) {
                System.out.printf("算法3出错");
                break;
            }
        }
    }

    public static void sort2(ArrayList<Integer> list) {
        if (list == null || list.size() <= 1) {
            return; // 空列表或单个元素无需排序
        }

        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{0, list.size() - 1});

        while (!stack.isEmpty()) {
            int[] arr = stack.pop();
            int headIndex = arr[0];
            int endIndex = arr[1];

            if (headIndex >= endIndex) {
                continue;
            }

            int midIndex = headIndex+ThreadLocalRandom.current().nextInt(endIndex - headIndex + 1);
            Integer pivot = list.get(midIndex);

            int left = headIndex;
            int right = endIndex;

            for (int i = headIndex; i <= right; i++) {

                Integer integer = list.get(i);
                if (integer < pivot) {
                    swap(list, left, i);
                    if (left == midIndex) {
                        midIndex = i;
                    }
                    else if (i == midIndex) {
                        midIndex = left;
                    }
                    left++;
                } else if (integer > pivot) {
                    swap(list, right, i);
                    if (right == midIndex) {
                        midIndex = i;
                    }
                    else if (i == midIndex) {
                        midIndex = right;
                    }
                    i--;
                    right--;
                }

            }

            swap(list, midIndex, left);
            int pivotFinalIndex = left;

            // 4. 压栈左右子区间（注意排除基准本身）
            stack.push(new int[]{headIndex, pivotFinalIndex - 1}); // 左区间：小于基准的元素
            stack.push(new int[]{pivotFinalIndex + 1, endIndex});   // 右区间：大于基准的元素
        }
    }

    public static void sort3(ArrayList<Integer> list) {
        if (list == null || list.size() <= 1) {
            return;
        }

        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{0, list.size() - 1});

        while (!stack.isEmpty()) {
            int[] arr = stack.pop();
            int headIndex = arr[0];
            int endIndex = arr[1];

            if (headIndex >= endIndex) {
                continue;
            }

            // 随机选择基准（不交换到头部，保持原位置）
            int pivotIndex = headIndex + ThreadLocalRandom.current().nextInt(endIndex - headIndex + 1);
            int pivot = list.get(pivotIndex);

            int left = headIndex;   // 左指针：小于基准的区域边界
            int right = endIndex;   // 右指针：大于基准的区域边界
            int i = headIndex;      // 遍历指针

            while (i <= right) {
                int current = list.get(i);

                if (current < pivot) {
                    // 当前元素小于基准：交换到左指针位置
                    swap(list, i, left);

                    // 特殊处理：如果交换的是基准的位置，更新基准索引
                    if (left == pivotIndex) {
                        pivotIndex = i;
                    } else if (i == pivotIndex) {
                        pivotIndex = left;
                    }

                    left++;
                    i++;
                } else if (current > pivot) {
                    // 当前元素大于基准：交换到右指针位置
                    swap(list, i, right);

                    // 特殊处理：如果交换的是基准的位置，更新基准索引
                    if (right == pivotIndex) {
                        pivotIndex = i;
                    } else if (i == pivotIndex) {
                        pivotIndex = right;
                    }

                    right--;
                    // i不移动（交换过来的新元素需要重新判断）
                } else {
                    // 等于基准：直接跳过
                    i++;
                }
            }

            // 将基准移动到最终位置（left的位置）
            swap(list, pivotIndex, left);
            int pivotFinalIndex = left;

            // 压栈左右子区间
            stack.push(new int[]{headIndex, pivotFinalIndex - 1});
            stack.push(new int[]{pivotFinalIndex + 1, endIndex});
        }
    }

    private static void swap(ArrayList<Integer> list, int i, int j) {
        int temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }


    public static void sort(ArrayList<Integer> al) {
        if (al.size() > 1) {
            ArrayList<Integer> smaller = new ArrayList<Integer>();
            ArrayList<Integer> same = new ArrayList<Integer>();
            ArrayList<Integer> bigger = new ArrayList<Integer>();

            Integer chooseItem = al.get(al.size() / 2);
            for (Integer a : al) {
                if (a < chooseItem) {
                    smaller.add(a);
                } else if (a > chooseItem) {
                    bigger.add(a);
                } else {
                    same.add(a);
                }
            }

            sort(smaller);
            sort(bigger);

            al.clear();
            al.addAll(smaller);
            al.addAll(same);
            al.addAll(bigger);
        }
    }
}
