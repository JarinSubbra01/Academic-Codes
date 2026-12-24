#include<bits/stdc++.h>
using namespace std;

// 1 1 1 2 2 3 4 4 5

//1-3
//2-2
//3-1
//4-2
//5-1

//3 2 1 2 1

int main(){
    int n;
    cin>>n;
    vector<int>vec(n); // 1 1 1 2 2 3 4 4 5
    for(int i=0;i<n;i++){
        cin>>vec[i];
    }

    vector<int>vectorcount(n,0); //0,3,0,0,0

    for(int i=0;i<n;i++){
        vectorcount[vec[i]]++;

    }

   for(int i=0;i<vectorcount.size();i++){
    cout<<vectorcount[i]<<" ";
   }cout<<endl;
}