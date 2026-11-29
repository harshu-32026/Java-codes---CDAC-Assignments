#include <iostream>
using namespace std;

int main(){

    for(int i=1;i<=5;i++){

           cout<<"helllooo i = "<<i<<endl;
           if(i==3){
            break;
           }
    }

        cout<<" ============== continue =================  "<<endl;
        for(int i=1;i<=5;i++){
              if(i==3){
                continue;
              }
           cout<<"helllooo i = "<<i<<endl;

       }

        cout<<" ============== return =================  "<<endl;
        for(int i=1;i<=5;i++){

           cout<<"helllooo i = "<<i<<endl;
              if(i==3){
                return 0;
              }


       }

         cout<<"Hiiiiiii"<<endl; // not print because program is return form mid
}
