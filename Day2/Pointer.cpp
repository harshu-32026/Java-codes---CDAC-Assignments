

#include<iostream>
using namespace std;

void SwapNUMpointer(int &num1,int &num2){
    int temp;
    temp=num1;
    num1=num2;
    num2=temp;

}

void Swapmethod2(int *num1,int *num2){
    int temp;
     temp=*num1;
    *num1=*num2;
    *num2=temp;

}

int main()
{
    int num1= 155,num2=254 ;
    cout<<"Before swap num 1 = "<<num1<<" num 2 = "<<num2<<endl;
    cout<<"Swap the element "<<endl;
      SwapNUMpointer(num1,num2);
     cout<<"After swap num 1 = "<<num1<<" num 2 = "<<num2<<endl;

     cout<<"======================================="<<endl;

     cout<<"Before swap num 1 = "<<num1<<" num 2 = "<<num2<<endl;
     cout<<"Swap the element "<<endl;
     Swapmethod2(&num1,&num2);
      cout<<"After swap num 1 = "<<num1<<" num 2 = "<<num2<<endl;
}

