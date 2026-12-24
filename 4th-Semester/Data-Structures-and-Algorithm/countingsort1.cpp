#include<bits/stdc++.h>
using namespace std;

void countingsort(vector<int>&vec,int n){
    int maxx=INT_MIN;
    for(int i=0;i<n;i++){
        if(vec[i]>maxx){
            maxx=vec[i];
        }
    }

    vector<int>counting(maxx+1,0);
    for(int i=0;i<n;i++){
        counting[vec[i]]++;
    }

    int sum=0;
    for(int i=0;i<maxx+1;i++){
        sum=sum+counting[i];
        counting[i]=sum;
    }

    vector<int>output(n,0);
    for(int i=n-1;i>=0;i--){
        int index=--counting[vec[i]];
        output[index]=vec[i];
    }

    for(int i=0;i<n;i++){
        vec[i]=output[i];
    }
}

int main(){
     int n;
    cin>>n;
    vector<int>vec(n);
    for(int i=0;i<n;i++){
        cin>>vec[i];
    }

    countingsort(vec,n);

    for(auto x:vec){
        cout<<x<<" ";
    }cout<<endl;

}
