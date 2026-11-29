
#include<iostream>
using namespace std;

class intArray{
     int len;
     int *arr;

 public:
    intArray(){
         len=5;
         arr=new int[len];
    }

    intArray(int i){
         len=i;
         arr=new int[len];
    }

      void accept_data(){
          int i;
          for(i=0;i<len;i++){
            cout<<"Enter the number \n";
            cin>>arr[i];
          }
          cout<<"\n";
      }

      void display(){
           cout<<"arr : "<<arr<<endl;

           int i;
            for(i=0;i<len;i++){
            cout<<arr[i]<<"\t";
          }
          cout<<"\n";

      }


     ~intArray(){
         cout<<"This is destructor \n";
         delete []arr;
      }
};



int main(){

     intArray obj;
     obj.accept_data();
     obj.display();

     intArray obj2(obj);
     obj2.display();

     cout<<"Obj : "<<&obj<<endl;
     cout<<"Obj2 : "<<&obj2<<endl;


}
