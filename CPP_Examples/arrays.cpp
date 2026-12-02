#include <iostream>

int main(){

    int CAPACITY = 5;
    int scores[CAPACITY];

    //scores[0] = 90;
    scores[2] = 50;
    scores[3] = 100;
    scores[4] = 95;
    scores[1] = 70;

    for(int i = 0; i < CAPACITY; i++){
        std::cout << scores[i] << "\n";
    }

    return 0;
}