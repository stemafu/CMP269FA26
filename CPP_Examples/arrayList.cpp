

#include <iostream>

class ArrayList{
    private:
    int CAPACITY = 10;
    int* nums = new int[10];

    int* num = new int;
    int size = 0;

    public:
    ArrayList(){
        //nums[CAPACITY];

        size  = 0;
    }

    /* a destructor 

    This is a special method that gets called automatically in 
    C++ when an object associated with this class is being destroyed.
    */
   ~ArrayList(){
    delete num;
    delete[] nums;

    std::cout << "This is the destructor in action. \n";
   }

    void add(int num){

        if(size == CAPACITY){
          // Resize my array
          resize();

        }
        nums[size] = num;
        size++;
    }


    int get(int index){

        return nums[index];
    }

    int sizep(){
        return size;
    }

    bool isEmpty(){
        return (size == 0);
    }

    private:
    void resize(){
        CAPACITY = CAPACITY  * 2;
        int* bigger_array = new int[CAPACITY];


        for(int i = 0; i < size; i++){
            bigger_array[i] = nums[i];
        }

        delete [] nums;

        nums = bigger_array;
        
    }
};



int main(){

    ArrayList list;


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

    std::cout << "is empty = " << list.isEmpty() << "\n";
    std::cout << "size  = " << list.sizep() << "\n";
    return 0;
}