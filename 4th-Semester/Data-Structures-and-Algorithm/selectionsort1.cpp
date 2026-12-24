#include<bits/stdc++.h>
using namespace std;

void selectionsort(vector<int>&vec,int n){
    for(int i=0;i<n-1;i++){
        int minn=i;
        for(int j=i+1;j<n;j++){
            if(vec[j]<vec[minn]){
                minn=j;
            }
        }

        int temp=vec[i];
        vec[i]=vec[minn];
        vec[minn]=temp;
    }
}

int main(){
    int n;
    cin>>n;
    vector<int>vec(n);
    for(int i=0;i<n;i++){
        cin>>vec[i];
    }

    selectionsort(vec,n);

    for(auto x:vec){
        cout<<x<<" ";
    }cout<<endl;
}