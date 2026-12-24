#include<bits/stdc++.h>
#define e endl 
using namespace std;
int main(){
    int n;
    cin>>n;
    vector<int> activity(n),start(n),finish(n);

    for(int i=0;i<n;i++){
        cin>>activity[i]>>start[i]>>finish[i];
    }

    for(int i=0;i<n-1;i++){
        for(int j=i+1;j<n;j++){
            if(finish[i]>finish[j]){
                swap(activity[i],activity[j]);
                swap(start[i],start[j]);
                swap(finish[i],finish[j]);
            }
        }
    }

    int count=1;
    int lastfinish=finish[0];
    cout<<"selected activity= "<<activity[0]<<" ";
    for(int i=1;i<n;i++){
        if(start[i]>=lastfinish){
            count++;
            cout<<activity[i]<<" ";
            lastfinish=finish[i];
        }
    }
    cout<<e;

    cout<<count<<e;
}
