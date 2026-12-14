
# To create a class in Python, we use the keyword class

class Person:

    def __init__(self, name, age, height = 3):
        self.__name = name
        self.__age = age
        self.__height = height
    
    def setName(self, name):
        self.__name = name
    
    def getName(self):
        return self.__name
    
    def setAge(self, age):
        self.__age = age

    def getAge(self):
        return self.__age

    def setHeight(self, height):
        self.__height = height
    
    def getHeight(self):
        return self.__height
    
    def display(self):
        print("Name:", self.getName())
        print("Age:", self.getAge())
        print("Height:", self.getHeight())

def main():

    p1 = Person("Drink Water", 18, 5.0)

    p1.display()

    filePerson = open("person.csv")

    totalAges = 0
    totalHeights = 0.0
    isHeader = True
    for line in filePerson:

        if(isHeader == False):
            listLine = line.split(",")
            #print(listLine[0])
            
            totalAges = totalAges + int(listLine[1])
            totalHeights = totalHeights + float(listLine[2])
        
        else:
            isHeader = False

    print("Total age:", totalAges) 
    print("Total height:", totalHeights)  

    filePerson.close()

main()

