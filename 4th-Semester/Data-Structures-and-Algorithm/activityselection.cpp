#include<bits/stdc++.h>
#define e '\n'
using namespace std;

int main(){
    int n;
    cin>>n;
    float activity[n],start[n],finish[n];
    for(int i = 0; i<n; i++){ 
        cin>>activity[i]>>start[i]>>finish[i]; 
    }
    for(int i = 0; i<n-1; i++){ 
        for(int j = i+1; j < n; j++){  
            if(finish[i]>finish[j]){
                swap(activity[i],activity[j]);
                swap(start[i],start[j]);
                swap(finish[i],finish[j]);
            }
         } 
        }

    int count = 1;
    int lastFinish = finish[0];

    cout<<"the selected activities: "<<activity[0]<<" ";

    for(int i = 1; i<n; i++){
        if(start[i] >= lastFinish){
            cout<<activity[i]<<" "; 
            lastFinish = finish[i];
            count++; 
        } 
    
    }

    cout<<e<<"total activites: "<<count<<e;
}