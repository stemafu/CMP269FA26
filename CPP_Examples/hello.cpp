
#include <iostream>


/*

This is just a multiline comment in C++

It is possible to create functions in C++

In C++ a function definition start with a return type
followed by the function name, followed by parameter list
if the function requires any.

If the function does not return a type, it is return type is void.
*/

void printHello(){
    std::cout << "Hello Space! \n";
}


/*
Let us write a function that takes a number and computes the 
factorial of that number
*/
int factorial(int n){
    if (n < 0){
        return -1;
    }

    if( n == 0 || n == 1){
        return 1;
    }else{

        int total = 1;

        for(int i = 1; i <= n; i++){
            total = total * i;
        }


        return total;
    }

}


int fact(int n){

    if(n == 0 || n == 1){
        return 1;
    }else{
        return fact(n - 1) * n;
    }
}

int main(){

    std::cout << "Hello World! \n" ;
    
    std::cout << "This is coming from Lehman College.\n";

    int count = 0;
    while(count < 10){

        std::cout << count << "\n";
        count++;
    }

    int total = 0;
    for(int i = 0; i < 10; i++){
        std::cout << "i is " << i << "\n";
        total = total + i;
    }

    std::cout << "Total is " << total << "\n";





    /*
    A method does nothing until it is called.
    */
   printHello();

   int x = factorial(5);

   std::cout << "The factorial of 5 is " << x << "\n";


  int y = fact(6);

   std::cout << "The factorial of 6 is " << y << "\n";


    return 0;
}