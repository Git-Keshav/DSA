import java.util.*;

class Solution {
    public int[] sortItems(
        int itemCount,
        int initialGroupCount,
        int[] itemGroup,
        List<List<Integer>> prerequisitesByItem
    ) {
        int totalGroups = initialGroupCount;

        for (int itemIndex = 0; itemIndex < itemCount; itemIndex++) {
            if (itemGroup[itemIndex] == -1) {
                itemGroup[itemIndex] = totalGroups++;
            }
        }

        List<Integer>[] dependentsByItem = new ArrayList[itemCount];
        List<Integer>[] dependentsByGroup = new ArrayList[totalGroups];

        for (int itemIndex = 0; itemIndex < itemCount; itemIndex++) {
            dependentsByItem[itemIndex] = new ArrayList<>();
        }

        for (int groupId = 0; groupId < totalGroups; groupId++) {
            dependentsByGroup[groupId] = new ArrayList<>();
        }

        int[] remainingItemPrereqs = new int[itemCount];
        int[] remainingGroupPrereqs = new int[totalGroups];

        for (int itemIndex = 0; itemIndex < itemCount; itemIndex++) {
            for (int prereqItem : prerequisitesByItem.get(itemIndex)) {
                dependentsByItem[prereqItem].add(itemIndex);
                remainingItemPrereqs[itemIndex]++;

                if (itemGroup[prereqItem] != itemGroup[itemIndex]) {
                    dependentsByGroup[itemGroup[prereqItem]].add(itemGroup[itemIndex]);
                    remainingGroupPrereqs[itemGroup[itemIndex]]++;
                }
            }
        }

        List<Integer> orderedItems = topologicalSort(
            dependentsByItem, remainingItemPrereqs, itemCount
        );

        List<Integer> orderedGroups = topologicalSort(
            dependentsByGroup, remainingGroupPrereqs, totalGroups
        );

        if (orderedItems.size() != itemCount ||
            orderedGroups.size() != totalGroups) {
            return new int[0];
        }

        List<Integer>[] itemsByGroup = new ArrayList[totalGroups];

        for (int groupId = 0; groupId < totalGroups; groupId++) {
            itemsByGroup[groupId] = new ArrayList<>();
        }

        for (int orderedItem : orderedItems) {
            itemsByGroup[itemGroup[orderedItem]].add(orderedItem);
        }

        int[] sortedItems = new int[itemCount];
        int resultIndex = 0;

        for (int orderedGroup : orderedGroups) {
            for (int groupedItem : itemsByGroup[orderedGroup]) {
                sortedItems[resultIndex++] = groupedItem;
            }
        }

        return sortedItems;
    }

    private List<Integer> topologicalSort(
        List<Integer>[] dependentsByNode,
        int[] remainingPrereqs,
        int nodeCount
    ) {
        Queue<Integer> readyQueue = new LinkedList<>();
        List<Integer> topologicalOrder = new ArrayList<>();

        for (int nodeIndex = 0; nodeIndex < nodeCount; nodeIndex++) {
            if (remainingPrereqs[nodeIndex] == 0) {
                readyQueue.offer(nodeIndex);
            }
        }

        while (!readyQueue.isEmpty()) {
            int currentNode = readyQueue.poll();
            topologicalOrder.add(currentNode);

            for (int dependentNode : dependentsByNode[currentNode]) {
                remainingPrereqs[dependentNode]--;

                if (remainingPrereqs[dependentNode] == 0) {
                    readyQueue.offer(dependentNode);
                }
            }
        }

        return topologicalOrder;
    }
}