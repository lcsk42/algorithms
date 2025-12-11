package com.lcsk42.algorithms.sort;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public final class SortUtil {
    private SortUtil() {
    }

    private static final Random RANDOM;
    private static final long SEED;

    static {
        SEED = System.currentTimeMillis();
        RANDOM = new Random(SEED);
    }

    /**
     * 交换数组中指定两个位置的元素
     *
     * @param array 目标数组
     * @param i     第一个元素的索引
     * @param j     第二个元素的索引
     * @param <T>   数组元素类型
     */
    public static <T> void swap(T[] array, int i, int j) {
        if (i != j) {
            final T temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    /**
     * 比较第一个元素是否小于第二个元素
     *
     * @param firstElement  第一个元素
     * @param secondElement 第二个元素
     * @return 若第一个元素小于第二个元素返回 true，否则返回 false
     */
    public static <T extends Comparable<T>> boolean less(T firstElement, T secondElement) {
        return firstElement.compareTo(secondElement) < 0;
    }

    /**
     * 比较第一个元素是否大于第二个元素
     *
     * @param firstElement  第一个元素
     * @param secondElement 第二个元素
     * @return 若第一个元素大于第二个元素返回 true，否则返回 false
     */
    public static <T extends Comparable<T>> boolean greater(T firstElement, T secondElement) {
        return firstElement.compareTo(secondElement) > 0;
    }

    /**
     * 比较第一个元素是否大于等于第二个元素
     *
     * @param firstElement  第一个元素
     * @param secondElement 第二个元素
     * @return 若第一个元素大于等于第二个元素返回 true，否则返回 false
     */
    static <T extends Comparable<T>> boolean greaterOrEqual(T firstElement, T secondElement) {
        return firstElement.compareTo(secondElement) >= 0;
    }

    /**
     * 打印列表元素到标准输出
     *
     * @param listToPrint 要打印的列表
     */
    static void print(List<?> listToPrint) {
        String result = listToPrint.stream().map(Object::toString).collect(Collectors.joining(" "));
        System.out.println(result);
    }

    /**
     * 打印数组元素到标准输出
     *
     * @param array 要打印的数组
     */
    static <T> void print(T[] array) {
        System.out.println(Arrays.toString(array));
    }

    /**
     * 翻转数组中指定范围的元素顺序
     *
     * @param array 目标数组
     * @param left  左边界（包含）
     * @param right 右边界（包含）
     */
    public static <T extends Comparable<T>> void flip(T[] array, int left, int right) {
        while (left <= right) {
            swap(array, left++, right--);
        }
    }

    /**
     * 检查数组是否按升序排序
     *
     * @param array 要检查的数组
     * @return 若数组有序返回 true，否则返回 false
     */
    public static <T extends Comparable<T>> boolean isSorted(T[] array) {
        for (int i = 1; i < array.length; i++) {
            if (less(array[i], array[i - 1])) {
                return false;
            }
        }
        return true;
    }

    /**
     * 检查列表是否按升序排序
     *
     * @param list 要检查的列表
     * @return 若列表有序返回 true，否则返回 false
     */
    public static <T extends Comparable<T>> boolean isSorted(List<T> list) {
        for (int i = 1; i < list.size(); i++) {
            if (less(list.get(i), list.get(i - 1))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 生成双精度浮点数数组的函数，数组大小预定义。
     *
     * @param size 结果数组的大小
     * @return 随机生成的双精度浮点数数组，每个元素范围在 [0, 1) 之间
     */
    public static Double[] generateArray(int size) {
        Double[] arr = new Double[size];
        for (int i = 0; i < size; i++) {
            arr[i] = generateDouble();
        }
        return arr;
    }

    /**
     * 生成双精度浮点数的函数。
     *
     * @return 范围在 [0, 1) 之间的双精度浮点数
     */
    public static Double generateDouble() {
        return RANDOM.nextDouble();
    }

    /**
     * 生成整数值的函数。
     *
     * @return 范围在 [0, n) 之间的整数值
     */
    public static int generateInt(int n) {
        return RANDOM.nextInt(n);
    }
}
