#include <stdio.h>
#include <conio.h>
    int sumofdigit(int n)
    {
        if(n==0)
        {
            return 0;
        }
        else
        {
            return (n % 10) + sumofdigit(n / 10);
        }
    }
int main()
    {
        int num;
        printf("Enter number for sum of digits:-");
        scanf("%d",&num);
        int total = sumofdigit(num);
        printf("Sum of given number is:-%d",total);
        return 0;
    }