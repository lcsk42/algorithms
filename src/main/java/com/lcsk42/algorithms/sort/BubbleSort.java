package com.lcsk42.algorithms.sort;

public class BubbleSort implements SortAlgorithm {

    /**
     * 实现通用的冒泡排序算法。
     * <p>
     * 时间复杂度：
     * - 最佳情况：O(n) —— 数组已排序。
     * - 平均情况：O(n^2)
     * - 最坏情况：O(n^2)
     * </p>
     * <p>
     * 空间复杂度：O(1) —— 原地排序。
     * </p>
     *
     * @param array 待排序的数组。
     * @param <T>   数组中元素的类型。
     * @return 排序后的数组。
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
        for (int i = 1, size = array.length; i < size; ++i) {
            boolean swapped = false;
            for (int j = 0; j < size - i; ++j) {
                if (SortUtil.greater(array[j], array[j + 1])) {
                    SortUtil.swap(array, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return array;
    }
}
