package com.btaskin.scorpusecase.utils;

import com.btaskin.scorpusecase.dto.PostQ3Dto;

import java.util.*;
import java.util.stream.Collectors;

public abstract class SortUtil {
    public static List<PostQ3Dto> mergePosts(List<List<PostQ3Dto>> listOfPostLists) {
        Set<Long> seenPostIds = new HashSet<>();    // Keep track of duplicate posts.
        List<PostQ3Dto> mergedList = new ArrayList<>();

        List<ListIterator<PostQ3Dto>> iterators = listOfPostLists.stream()
                .map(list -> list.listIterator(list.size()))
                .collect(Collectors.toList());

        List<PostQ3Dto> currentPosts = new ArrayList<>(Collections.nCopies(listOfPostLists.size(), null));

        for (int i = 0; i < listOfPostLists.size(); i++) {
            if (iterators.get(i).hasPrevious()) {
                currentPosts.set(i, iterators.get(i).previous());
            }
        }

        while (true) {
            int maxIndex = -1;
            for (int i = 0; i < listOfPostLists.size(); i++) {
                if (currentPosts.get(i) != null &&
                        (maxIndex == -1 ||
                                currentPosts.get(i).getCreatedAt().compareTo(currentPosts.get(maxIndex).getCreatedAt()) > 0)) {
                    maxIndex = i;
                }
            }

            if (maxIndex == -1) {
                break;
            }

            if (seenPostIds.add(currentPosts.get(maxIndex).getId())) {  // Add the post id to seenPostIds list and add to result list if successful.
                mergedList.add(currentPosts.get(maxIndex));
            }

            if (iterators.get(maxIndex).hasPrevious()) {
                currentPosts.set(maxIndex, iterators.get(maxIndex).previous());
            } else {
                currentPosts.set(maxIndex, null);
            }
        }

        return mergedList;
    }

}