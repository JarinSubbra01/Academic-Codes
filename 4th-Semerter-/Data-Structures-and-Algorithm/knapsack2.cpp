#include<bits/stdc++.h>
#define e endl
using namespace std;
int main(){
    int n;
    cin>>n;
    vector<float> value(n),weight(n),ratio(n);
    for(int i=0;i<n;i++){
        cin>>value[i];
    }
    for(int i=0;i<n;i++){
        cin>>weight[i];
    }
    for(int i=0;i<n;i++){
        ratio[i]=value[i]/weight[i];
    }
    int bagcapacity;
    cin>>bagcapacity;
    for(int i=0;i<n-1;i++){
        for(int j=i+1;j<n;j++){
            if(ratio[i]<ratio[j]){
            swap(ratio[i],ratio[j]);
            swap(value[i],value[j]);
            swap(weight[i],weight[j]);
            }
        }
    }
    int totalmoney=0;

    for(int i=0;i<n;i++){
        if(bagcapacity>=weight[i]){
            bagcapacity=bagcapacity-weight[i];
            totalmoney=totalmoney+value[i];
        }
        else{
            totalmoney=totalmoney+(bagcapacity*ratio[i]);
            break;
        }
    }

    cout<<"total money= "<<totalmoney<<e;
    
}
