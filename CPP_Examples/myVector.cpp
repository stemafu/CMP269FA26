

#include <iostream>

class MyVector{
    private:
    int CAPACITY = 10;
    int* nums = new int[10];

    int* num = new int;
    int size = 0;

    public:
    MyVector(){
        //nums[CAPACITY];

        size  = 0;
    }

    /* a destructor 

    This is a special method that gets called automatically in 
    C++ when an object associated with this class is being destroyed.
    */
   ~MyVector(){
    delete num;
    delete[] nums;

    std::cout << "This is the destructor in action. \n";
   }
 /*
 */
    void add(int num);
    int get(int index);

    int sizep();

    bool isEmpty();
};


bool MyVector::isEmpty(){
    return size == 0;
}







int main(){

    MyVector list;

/*
    list.add(10);
    list.add(90);
    list.add(100);
    list.add(70);
    list.add(50);
    list.add(40);
    list.add(40);
    list.add(40);
    list.add(40);
    list.add(40);
    list.add(40);


    std::cout << list.get(0) << "\n";
    std::cout << list.get(1) << "\n";
*/
    std::cout << "is empty = " << list.isEmpty() << "\n";
    //std::cout << "size  = " << list.sizep() << "\n";
    return 0;
}