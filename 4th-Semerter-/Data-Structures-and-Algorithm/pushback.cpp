#include<bits/stdc++.h>
using namespace std;

int main(){
    int n;
    cin>>n;
    vector<int> vec(n);  //1 2 3 4 5
                        
    vector<int>vectornew; //2 3 4 5 6

    for(int i=0;i<n;i++){
        cin>>vec[i];
    }

    for(int i=0;i<n;i++){
        vectornew.push_back(vec[i]+1);
    }

    for(int i=0;i<n;i++){
        cout<<vectornew[i]<<" ";
    }cout<<endl;

    
}