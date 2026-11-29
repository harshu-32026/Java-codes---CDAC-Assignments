//5. Using pointers, write your own functions for the following:
//i.
//String comparison
//ii.
//iii.
//iv.
//String concatenate
//String copy
//String length


#include<iostream>
using namespace std;

int strlenth(char *s){
    int i;
    for(i=0;s[i]!='\0';i++);
    return i;
}

char* mystrcpy(char *dest,char *sour){
       int i;
       for(i =0;sour[i]!='\0';i++){
        dest[i]=sour[i];
       }
       dest[i]='\0';
       return dest;
}


char*  strcpysec(char *dest,char *sour ){
         char* add=dest;
             while(*sour){
                *dest=*sour;
                dest++;
                sour++;
             }

         *dest='\0';

         return dest;
}

int comparison(char* s1,char *s2){
        int i=0;
        while(s1[i]!='\0'&& s2[i]!='\0'){
              if(s1[i]!=s2[i]){
                   break;
              }
              i++;
        }
        return s1[i]-s2[i];
}

char*  strconcatenate(char *dest,char *sour ){
         int i,j;
         for(i=0;dest[i]!='\0';i++);

         for(j=0;sour[j]!='\0';j++,i++){
            dest[i]=sour[j];
         }
         dest[i]='\0';

         return dest;
}

int main(){

       char s[]="helloo ";
       cout<<"length of array == "<<strlenth(s)<<endl;

       char s1[]="helloo ";
       char d[]="";
       mystrcpy(d,s1);
       cout<<"d char array == "<<d<<endl;

       char s2[]="helloo ";
       char d2[]="";
       strcpysec(d2,s2);
       cout<<"strcpysec char array == "<<d<<endl;


       char s3[]="helloo ";
       char d3[100]="Pune, ";
       strconcatenate(d3,s3);
       cout<<"str concatenate char arrays == "<<d3<<endl;

        char s4[]="Puneregr";
        char d4[100]="Pune";
        int res1= comparison(s4,d4);
        if(res1==0){
            cout<<"str is equal !! = "<<res1<<endl;
        }else  if(res1>0 || res1<0){
            cout<<"str is Not equal !! = "<<res1<<endl;
        }


}
