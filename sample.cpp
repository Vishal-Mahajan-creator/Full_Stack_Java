#include <iostream>
using namespace std;

class Animal {
public:
    virtual void sound() {
        cout << "Animal makes a sound" << endl;
    }
};

class Dog : public Animal {
public:
    void sound()  {
        cout << "Dog barks" << endl;
    }
};

class Cat : public Animal {
public:
    void sound() override {
        cout << "Cat meows" << endl;
    }
};

int main() {
    Animal* a;  // Base class pointer

    a = new Dog();  // Points to Dog object
    a->sound();     // Output: Dog barks

    a = new Cat();  // Points to Cat object
    a->sound();     // Output: Cat meows

    a = new Animal();  // Points to Dog object
    a->sound(); 

    delete a;       // Clean up
    return 0;
}
