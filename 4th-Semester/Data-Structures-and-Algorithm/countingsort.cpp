#include<bits/stdc++.h>
using namespace std;

void countingsort(vector<int>&vec,int n){
    int maxx=INT_MIN;
    for(int i=0;i<n;i++){
        if(vec[i]>maxx){
            maxx=vec[i];
        }
    }

    vector<int>countingvec(maxx+1,0);//0,0,0,0
    for(int i=0;i<n;i++){
        countingvec[vec[i]]++;
    }

    int sum=0;
    for(int i=0;i<maxx+1;i++){
        sum=sum+countingvec[i];
        countingvec[i]=sum;
    }
 
    vector<int>outputvec(n,0);  //1 1 2 3 3 3
    for(int i=n-1;i>=0;i--){
        int index=--countingvec[vec[i]];
        outputvec[index]=vec[i];
    }

    for(int i=0;i<n;i++){
        vec[i]=outputvec[i];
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