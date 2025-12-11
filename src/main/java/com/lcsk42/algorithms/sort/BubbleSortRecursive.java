package com.lcsk42.algorithms.sort;

public class BubbleSortRecursive implements SortAlgorithm {
    /**
     * @param array 待排序的数组。
     * @param <T>   数组中元素的类型。
     * @return 排序后的数组。
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
        bubbleSort(array, array.length);
        return array;
    }

    /**
     * 递归实现的冒泡排序算法
     *
     * @param array 包含元素的数组
     * @param <T>   数组中元素的类型。
     * @param len   给定数组的长度
     */
    private static <T extends Comparable<T>> void bubbleSort(T[] array, int len) {
        boolean swapped = false;
        for (int i = 0; i < len - 1; ++i) {
            if (SortUtil.greater(array[i], array[i + 1])) {
                SortUtil.swap(array, i, i + 1);
                swapped = true;
            }
        }
        if (swapped) {
            bubbleSort(array, len - 1);
        }
    }
}