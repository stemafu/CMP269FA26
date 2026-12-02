
#include <iostream>
#include <string>

class Person{

    private:
    std::string name;
    int age;

   public:

   Person(std::string newName, int x){
    age = x;
    name = newName;
   }



    void setAge(int x){
        age = x;
    }

    int getAge(){
        return age;
    }

    void setName(std::string newName){
        name = newName;
    }

    std::string getName(){
        return name;
    }


   void display(){
    std::cout << "Name: " << getName() << "\n";
    std::cout << "Age: " << getAge() << "\n";
   }

};


int main(){

    Person p1 ("Drink Water", 19);

    //p1.setAge(19);
    //p1.setName("Drink Water");

    Person p2 ("Nice Weather", 29);

    p2.setAge(29);
    p2.setName("Nice Weather");


    p1.display();

    p2.display();
  
    return 0;
}