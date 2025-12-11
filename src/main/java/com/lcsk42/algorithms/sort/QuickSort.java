package com.lcsk42.algorithms.sort;

public class QuickSort implements SortAlgorithm {

    /**
     * 快速排序算法
     * <p>
     * 时间复杂度：
     * - 最佳情况：O(n log n) – 每次划分将数组大致分为两半。
     * - 平均情况：O(n log n)
     * - 最坏情况：O(n^2) – 当划分持续产生不平衡分割时发生。
     * </p>
     * <p>
     * 空间复杂度：O(log n) – 递归栈，原地排序。
     * </p>
     *
     * @see SortAlgorithm
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
        doSort(array, 0, array.length - 1);
        return array;
    }

    /**
     * 排序过程
     *
     * @param left  数组的起始索引
     * @param right 数组的结束索引
     * @param array 待排序的数组
     */
    private static <T extends Comparable<T>> void doSort(T[] array, final int left, final int right) {
        if (left < right) {
            final int pivot = randomPartition(array, left, right);
            doSort(array, left, pivot - 1);
            doSort(array, pivot, right);
        }
    }

    /**
     * 随机化数组以避免基本有序的序列
     *
     * @param array 待排序的数组
     * @param left  数组的起始索引
     * @param right 数组的结束索引
     * @return 数组的划分索引
     */
    private static <T extends Comparable<T>> int randomPartition(T[] array, final int left, final int right) {
        final int randomIndex = left + (int) (Math.random() * (right - left + 1));
        SortUtil.swap(array, randomIndex, right);
        return partition(array, left, right);
    }

    /**
     * 此方法查找数组的划分索引
     *
     * @param array 待排序的数组
     * @param left  数组的起始索引
     * @param right 数组的结束索引
     *              查找数组的划分索引
     */
    private static <T extends Comparable<T>> int partition(T[] array, int left, int right) {
        final int mid = (left + right) >>> 1;
        final T pivot = array[mid];

        while (left <= right) {
            while (SortUtil.less(array[left], pivot)) {
                ++left;
            }
            while (SortUtil.less(pivot, array[right])) {
                --right;
            }
            if (left <= right) {
                SortUtil.swap(array, left, right);
                ++left;
                --right;
            }
        }
        return left;
    }
}
