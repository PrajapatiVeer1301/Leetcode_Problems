# ## LOGIC:
# Store each string of list1 with its index in a dictionary.
# Traverse every string in list2.
# Check whether the string also exists in list1.
# If it exists, calculate the sum of both indexes.
# Keep the string with the minimum index sum.
# If multiple strings have the same minimum sum, keep all of them.

# ## ALGORITHM:
# 1. Create a dictionary to store strings and their indexes from list1.
# 2. Initialize min_sum with infinity.
# 3. Create an empty result list.
# 4. Traverse list2 using its index.
# 5. Check whether the current string exists in the dictionary.
# 6. Calculate the index sum.
# 7. If the sum is smaller than min_sum:
#       Update min_sum and clear the result list.
#       Add the current string to the result.
# 8. If the sum equals min_sum:
#       Add the current string to the result.
# 9. Return the result.

# ## CODE:

class Solution:
    def findRestaurant(self, list1: list[str], list2: list[str]) -> list[str]:

        # Store strings and their indexes from list1.
        index_map = {}

        for i, word in enumerate(list1):
            index_map[word] = i

        min_sum = float('inf')
        result = []

        # Traverse list2 and find common strings.
        for j, word in enumerate(list2):

            if word in index_map:

                # Calculate the sum of both indexes.
                total = index_map[word] + j

                # Found a smaller index sum.
                if total < min_sum:
                    min_sum = total
                    result = [word]

                # Found another string with the same minimum sum.
                elif total == min_sum:
                    result.append(word)

        return result


# ## DRY RUN:
# Input:
# list1 = ["Shogun", "Tapioca Express", "Burger King", "KFC"]
# list2 = ["KFC", "Shogun", "Burger King"]
#
# Step 1: Store list1 indexes in dictionary.
# Shogun = 0
# Tapioca Express = 1
# Burger King = 2
# KFC = 3
#
# Step 2: Check strings from list2.
#
# KFC:
# Index sum = 3 + 0 = 3
# Minimum sum = 3
# Result = ["KFC"]
#
# Shogun:
# Index sum = 0 + 1 = 1
# Minimum sum = 1
# Result = ["Shogun"]
#
# Burger King:
# Index sum = 2 + 2 = 4
# Ignore because 4 > 1.
#
# Output: ["Shogun"]


# ## INTERVIEW EXPLANATION:
# I use a dictionary to store every string from list1
# along with its index.
# Then I traverse list2 and check whether each string
# exists in the dictionary.
# If it exists, I calculate the sum of both indexes.
# I update the minimum sum and store all strings
# having the same minimum index sum.
# Finally, I return the result list.


# ## TIME COMPLEXITY:
# O(n + m), where n is the length of list1
# and m is the length of list2.
# Dictionary lookup takes O(1) on average.


# ## SPACE COMPLEXITY:
# O(n) for storing list1 strings and their indexes
# in the dictionary.
# The result list requires additional space.


# ## TRICK TO REMEMBER:
# Dictionary = Store string and index.
# Common string = Check in dictionary.
# Index sum = list1 index + list2 index.
# Minimum index sum = Keep the smallest sum.
# Same minimum sum = Add all matching strings.