#include<iostream>
using namespace std;

int ReverseNumber(int num){

    int rev=0;

    while(num>0){
        int rem = num%10;
        rev = (rev *10) + rem;
        num = num/10;
    }

       return rev;
}

int main()
{
    int num;
    cout<<"Enter the number = ";
    cin>>num;

     cout<<"Reverse Number = "<<ReverseNumber(num);

}
