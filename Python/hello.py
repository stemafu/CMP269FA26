
# This is a comment
print("Hello World")

# to create a function in python, we use the keyword
# def

def sum(num1, num2 = 3):
    total = num1 + num2
    return total


# Each and every Python function returns a value
# whether you specify this or not.
# If you do not specify a return, a Python function
# returns none.





print(sum(10, 20))
print(sum(10))

# Lists in Python
scores = [90, 40, 100, 45, 80, 86]
# Each value inside a list is at an index.

print(scores[-2])
print("Size of the list is", len(scores))

# Python is not strongly typed.

# let us compute the average of the scores
# In Python we have two types of division
# 1. integer division.. We use double / (//
# 2. regular division  We use a single /

total = 0

for score in scores:
    total = total + score

avg = total / len(scores)

print("Average is", avg)

# Python lists are mutable.
scores[0] = 100;

print(scores[0])







