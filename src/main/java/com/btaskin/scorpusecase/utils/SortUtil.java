package com.btaskin.scorpusecase.utils;

import com.btaskin.scorpusecase.dto.PostQ3Dto;

import java.util.ArrayList;
import java.util.List;

public abstract class SortUtil {

    public static List<PostQ3Dto> mergePosts(List<List<PostQ3Dto>> listOfPostLists) {
        List<PostQ3Dto> mergedList = new ArrayList<>();
        for (List<PostQ3Dto> postList : listOfPostLists) {
            mergedList.addAll(postList);
        }
        return SortUtil.mergeSort(mergedList, 0, mergedList.size() - 1);
    }

    public static List<PostQ3Dto> mergeSort(List<PostQ3Dto> posts, int l, int r) {
        if (l < r) {
            int middle = l + (r - l) / 2;

            mergeSort(posts, l, middle);
            mergeSort(posts, middle + 1, r);

            merge(posts, l, middle, r);
        }

        return posts;
    }

    private static void merge(List<PostQ3Dto> posts, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;

        List<PostQ3Dto> leftPosts = new ArrayList<>();
        List<PostQ3Dto> rightPosts = new ArrayList<>();

        for (int i = 0; i < n1; ++i) {
            leftPosts.add(posts.get(l + i));
        }

        for (int j = 0; j < n2; ++j) {
            rightPosts.add(posts.get(m + 1 + j));
        }

        int i = 0, j = 0;

        int k = l;
        while (i < n1 && j < n2) {
            if (leftPosts.get(i).getCreatedAt().compareTo(rightPosts.get(j).getCreatedAt()) <= 0) {
                posts.set(k, leftPosts.get(i));
                i++;
            } else {
                posts.set(k, rightPosts.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            posts.set(k, leftPosts.get(i));
            i++;
            k++;
        }

        while (j < n2) {
            posts.set(k, rightPosts.get(j));
            j++;
            k++;
        }
    }
}
