#include<bits/stdc++.h>
using namespace std;

int main(){
    vector<int>vec(n); 

      vector<int>outputvec(n,0);

      vector<int>cumulativesum;

    for(int i=n-1;i>=0;i--){
        int index=--countingvec[vec[i]];
        outputvec[index]=vec[i];
    }
}