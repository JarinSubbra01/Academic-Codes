#include<bits/stdc++.h>
using namespace std;

int main(){
   int n;
   cin>>n;
   vector<int> vec(n);

   for(int i=0;i<n;i++){
    cin>>vec[i];
   }

   //5 9 7 3 2 99 56 33 88 4782 

   int maximum=*max_element(vec.begin(),vec.end()); 
   cout<<maximum<<endl;

}