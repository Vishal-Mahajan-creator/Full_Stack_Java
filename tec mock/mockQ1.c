#include <stdio.h>
#include <conio.h>
struct car
{
    int Id;
    char model[20];
    float rent;
};
void main()
{

    struct car c1[3];
    int days;
    int total_rent;

    for (int i = 1; i < 4; i++)
    {

        printf("\n\nEnter details for car %d ", i);
        printf("\nEnter Id of car:-");
        scanf("%d", &c1[i].Id);
        printf("\nEnter car model:-");
        scanf("%s", &c1[i].model);
        printf("\nEnter car rent:-");
        scanf("%f", &c1[i].rent);
    }
    for (int i = 0; i < 4; i++)
    {
        printf("Enter the no of days to car rent:-");
        scanf("%d", days);
        printf("Car details:-");
        total_rent += c1[i].rent;
        total_rent += c1[i].rent * days;
        printf("\nThe car id is:-%d", c1[i].Id, "car model is:-%s", c1[i].model, "car rent:-%f", c1[i].rent, "Total rent:-", total_rent);
    }
}
