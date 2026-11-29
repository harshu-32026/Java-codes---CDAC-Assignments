
#include<iostream>
using namespace std;

int main(){
    int num1,num2,ch;



    do{
        cout<<" \n -Calculator--";
        cout<<" \n1. Addition";
        cout<<" \n2. Substraction";
        cout<<" \n3. Multily";
        cout<<" \n4. Division";
        cout<<" \n5. Exit\n";

        cout<<"Enter the Choice = " <<endl;
        cin>>ch;

        if(ch>0&& ch<5){
             cout<<"Enter the number 1 = ";
             cin>>num1;

             cout<<"Enter the number 2 = ";
             cin>>num2;
        }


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

         case 5:
         break;

        default:
            cout<<"enter valid choice!! "<<endl;
           break;

     }
    }while(ch!=5);
}
