// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: HW 13 - Sorting
// Resources used: None

import java.util.ArrayList;
/* Author: Briana Morrison, Hunter Platt */

public class SortingAlgorithms {

	/*
	 * Swaps the elements and indices i and j in list
	 * */
	private static <T> void swap(ArrayList<T> list, int i, int j) {
		if (i < 0 || i >= list.size())
			return;
		if (j < 0 || j >= list.size())
			return;
		T temp = list.get(i);
		list.set(i,list.get(j));
		list.set(j, temp);
	}
	
	// ####################
	// ## INSERTION SORT ## ----------------------------------------------------------------------
	// ####################
	// ## IMPORTANT: the code we've given you below has a small bug!
	// ##   You will need to look at this code and/or test, and fix the bug.
	// ####################
	/**
	 * Usually a slow sorting algorithm. Insertion sort. 
	 * @param list - An array of items
	 */
	public static <T extends Comparable<T>> void insertionSort(ArrayList<T> list) {
		for (int i = 1; i < list.size(); i++) {
			T val = list.get(i);
			int j = i - 1;
			while (j >= 0 && val.compareTo(list.get(j)) < 0) {
				list.set(j+1, list.get(j));
				j--;
			}
			list.set(j+1, val);
		}
	}

	// Helper method to do insertion sort on a part of an array, specified by indexes of start and end positions i, j
	public static <T extends Comparable<T>> void insertionSortByIndex(ArrayList<T> list, int i, int j) {
		for (int k = i + 1; k <= j; k++) {
			T val = list.get(k);
			int l = k - 1;
			while (l >= i && (val.compareTo(list.get(l)) < 0)) {
				list.set(l + 1, list.get(l));
				l--;
			}
			list.set(l + 1, val);
		}
	}

	//=================================================================================


	// ################
	// ## MERGE SORT ## ----------------------------------------------------------------------
	// ################	
	/**
	 * Fully recursive Merge sort and associated helper method.
	 * The second method below provides the portion of the arrayList
	 * (i.e., index i to j inclusive) that we want to sort.
	 * 
	 * @param list - An arrayList of items
	 */
	public static<T extends Comparable<T>> void mergeSort(ArrayList<T> list) {
		mergeSort(list, 0, list.size() - 1);
	}
	public static<T extends Comparable<T>> void mergeSort(ArrayList<T> list, int i, int j) {
		//TODO: write the body of this method
		if (i < j) {
			int mid = i + (j - i) / 2;
			mergeSort(list, i, mid);
			mergeSort(list, mid + 1, j);
			merge(list, i, mid, j);
		}
	}
	
	/**
	 * Merge method for Merge Sort algorithm.
	 * Your mergeSort algorithm will call this method as appropriate to do the merging.
	 * @param list - An arrayList of items
	 * @param i - lower bound index
	 * @param mid - middle index
	 * @param j - upper bound index 
	 */
	public static<T extends Comparable<T>> void merge(ArrayList<T> list, int i, int mid, int j) {
		// TODO: write the body of this method
		ArrayList<T> sortedList = new ArrayList<>();

		int left = i;
		int right = mid + 1;
		while (left <= mid && right <= j) {
			if (list.get(left).compareTo(list.get(right)) <= 0) {
				sortedList.add(list.get(left));
				left++;
			} else {
				sortedList.add(list.get(right));
				right++;
			}
		}

		while (left <= mid) {
			sortedList.add(list.get(left));
			left++;
		}
		while (right <= j) {
			sortedList.add(list.get(right));
			right++;
		}

		for (int k = 0; k < sortedList.size(); k++) {
			list.set(i + k, sortedList.get(k));
		}
	}

	//=================================================================================

	// #######################
	// ## HYBRID MERGE SORT ## ----------------------------------------------------------------------
	// #######################
	/**
	 * Hybrid recursive Merge sort and associated helper method.
	 * The second method below provides the portion of the arrayList
	 * (i.e., index i to j inclusive) that we want to sort.
	 * For this implementation, when the size of the portion of the arrayList
	 * to be sorted is less than 100 items, call insertionSort method to
	 * sort that chunk of the arrayList.
	 *
	 *
	 * @param list - An arrayList of items
	 */
	public static<T extends Comparable<T>> void mergeSortHybrid(ArrayList<T> list) {
		mergeSortHybrid(list, 0, list.size() - 1);
	}
	public static<T extends Comparable<T>> void mergeSortHybrid(ArrayList<T> list, int i, int j) {
		//TODO: write the body of this method
		// When the size of array to be sorted is < 100, call insertionSort rather than recurse
		if (i < j) {
			int diff = j - i;
			if (diff < 100) {
				insertionSortByIndex(list, i , j);
			}
			else {
				int mid = i + (j - i) / 2;
				mergeSort(list, i, mid);
				mergeSort(list, mid + 1, j);
				merge(list, i, mid, j);
			}
		}
	}

	//=================================================================================
	
	// ###############
	// ## QUICKSORT ## ----------------------------------------------------------------------
	// ###############	
	/**
	 * Fully recursive Quicksort and associated helper method.
	 * The second method below provides the portion of the arrayList
	 * (i.e., index i to j inclusive) that we want to sort.
	 * >>> Use any partition scheme that you like. 
	 * 
	 * @param list - An arrayList of items
	 */
	public static<T extends Comparable<T>> void quickSort(ArrayList<T> list) {
		quickSort(list, 0, list.size() - 1);
	}
	public static<T extends Comparable<T>> void quickSort(ArrayList<T> list, int i, int j) {
		//TODO: write the body of this method
		if (i < j) {
			int pivotIndex = partition(list, i, j);
			quickSort(list, i, pivotIndex - 1);
			quickSort(list, pivotIndex + 1, j);
		}
	}
	
	/**
	 * Partition method for Quicksort - Use any valid partition algorithm that you like.
	 * Your quickSort algorithm will call this method as appropriate to do the partitioning.
	 * @param list - An arrayList of items
	 * @param i - lower bound
	 * @param j - upper bound
	 */
	public static<T extends Comparable<T>> int partition(ArrayList<T> list, int i, int j) {
		//TODO: write the body of this method
		T pivotVal = list.get(j);
		int index = i;
		for (int k = i; k < j; k++) {
			if (list.get(k).compareTo(pivotVal) <= 0) {
				swap(list, index, k);
				index++;
			}
		}
		swap(list, index, j);
		return index;
	}
	
	//=================================================================================

        // ######################
	// ## HYBRID QUICKSORT ## ----------------------------------------------------------------------
	// ######################
	/**
	 * Hybrid Quicksort and associated helper method.
	 * The second method below provides the portion of the arrayList
	 * (i.e., index i to j inclusive) that we want to sort.
	 * >>> Use any partition scheme that you like.
	 * For this implementation, when the size of the portion of the arrayList
	 * to be sorted is less than 100 items, call insertionSort method to
	 * sort that chunk of the arrayList.
	 *
	 * @param list - An arrayList of items
	 */
	public static<T extends Comparable<T>> void quickSortHybrid(ArrayList<T> list) {
		quickSortHybrid(list, 0, list.size() - 1);
	}
	public static<T extends Comparable<T>> void quickSortHybrid(ArrayList<T> list, int i, int j) {
		//TODO: write the body of this method
		// When the size of array to be sorted is < 100, call insertionSort rather than recurse
		if (i < j) {
			int diff = j - i;
			if (diff < 100) {
				insertionSortByIndex(list, i , j);
			}
			else {
				int pivotIndex = partition(list, i, j);
				quickSort(list, i, pivotIndex - 1);
				quickSort(list, pivotIndex + 1, j);
			}
		}
	}

	/**
	 * Partition method for Quicksort - Use any valid partition algorithm that you like.
	 * Your quickSort algorithm will call this method as appropriate to do the partitioning.
	 * @param list - An arrayList of items
	 * @param i - lower bound
	 * @param j - upper bound
	 */
	public static<T extends Comparable<T>> int partitionHybrid(T[] list, int i, int j) {
		//TODO: write the body of this method
		return 0; // be sure to return the right value and not 0
	}

}