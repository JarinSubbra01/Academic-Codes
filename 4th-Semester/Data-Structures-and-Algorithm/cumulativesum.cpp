#include<bits/stdc++.h>
using namespace std;

 // 1 2 5 9 3 6
 // 1 3 8 17 20 26  cumulative sum / prefix sum

int main(){
    int n;
    cin>>n;
    vector<int> vector1(n); // 1 2 5 9 3 6

    for(int i=0;i<n;i++){
        cin>>vector1[i];
    }

    int sum=0;

    vector<int>vectorsum;   // 1 3 8 17 20 26

    for(int i=0;i<n;i++){
        sum=sum+vector1[i];
        vectorsum.push_back(sum);

    }

    for(int i=0;i<n;i++){
        cout<<vectorsum[i]<<" ";
    }cout<<endl;

    //cout<<sum<<endl;



    
 
}