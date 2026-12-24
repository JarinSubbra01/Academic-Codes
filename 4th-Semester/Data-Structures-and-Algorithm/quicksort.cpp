#include<bits/stdc++.h>
using namespace std;

int partition(vector<int>&vec, int first, int last){
    int pivot=vec[last];
    int i=first-1;
    for(int j=first;j<last;j++){
        if(vec[j]<=pivot){
            i++;
            swap(vec[i],vec[j]);
        }
    }

    swap(vec[i+1],vec[last]);
    return i+1;
}

void conqure(vector<int>&vec,int first, int last){
    if(first<last){
    int q = partition(vec,first,last);
   conqure(vec,first,q-1);
   conqure(vec,q+1,last);
    }
}

int main(){
    int n;
    cin>>n;
    vector<int>vec(n);
    for(int i=0;i<n;i++){
        cin>>vec[i];
    }

     conqure(vec,0,n-1);

    for(auto x:vec){
        cout<<x<<" ";
    }cout<<endl;
}