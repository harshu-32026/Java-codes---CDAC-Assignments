//1. Declare function and call it by reference and note the observations


#include<iostream>
using namespace std;

void swapnum(int &n ,int &m){
    int temp;
    temp=n;
    n=m;
    m=temp;

}

int main(){
       int n=52,m=55;
       cout<<"before swap = "<<n<<" " <<m<<endl;
       swapnum(n,m);
       cout<<"After swap = "<<n<<" " <<m<<endl;

}
