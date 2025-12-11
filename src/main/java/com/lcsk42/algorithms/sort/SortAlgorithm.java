package com.lcsk42.algorithms.sort;

import java.util.Arrays;
import java.util.List;

/**
 * 排序算法的通用接口
 */
@SuppressWarnings("rawtypes")
public interface SortAlgorithm {
    /**
     * 主方法数组排序算法
     *
     * @param unsorted - 待排序的数组
     * @return 排序后的数组
     */
    <T extends Comparable<T>> T[] sort(T[] unsorted);

    /**
     * 为需要处理 JCF(Java Collection Framework) 列表的算法提供的辅助方法
     *
     * @param unsorted - 待排序的列表
     * @return 排序后的列表
     */
    @SuppressWarnings("unchecked")
    default <T extends Comparable<T>> List<T> sort(List<T> unsorted) {
        return Arrays.asList(sort(unsorted.toArray((T[]) new Comparable[unsorted.size()])));
    }
}
