
#include<iostream>
using namespace std;

int main(){
    int num1,num2,ch;

    cout<<"Enter the number 1 = ";
    cin>>num1;

    cout<<"Enter the number 2 = ";
    cin>>num2;


        cout<<" \n -Calculator--";
        cout<<" \n1. Addition";
        cout<<" \n2. Substraction";
        cout<<" \n3. Multily";
        cout<<" \n4. Division";
        cout<<" \n5. Exit\n";

        cout<<"Enter the Choice = " <<endl;
        cin>>ch;


     switch(ch){
       case 1:
           cout<<"Addition = "<< num1+num2<<endl;
        break;
        case 2:
           cout<<"Addition = "<< num1-num2<<endl;
        break;
        case 3:
           cout<<"Addition = "<< num1*num2<<endl;
        break;
        case 4:
           cout<<"Addition = "<< num1/num2<<endl;
        break;
        default:
            cout<<"enter valid choice!! "<<endl;
           break;

     }

}
