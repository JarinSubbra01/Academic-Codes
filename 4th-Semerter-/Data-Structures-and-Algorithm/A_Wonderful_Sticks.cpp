#include<bits/stdc++.h>
#include<numeric>
#define int long long
#define e '\n'
#define cn cout<<"NO"<<e
#define cy cout<<"YES"<<e
#define pb push_back
#define vecc vector<int>vec(n)
#define arrforin for(int i=0;i<n;i++){  cin>>arr[i];  }
#define vecforin for(int i=0;i<n;i++){  cin>>vec[i];  }
#define arrsort sort(arr,arr+n)
#define vecsort sort(vec.begin(),vec.end())
#define vecrev reverse(str1.begin(),str1.end())
using namespace std;
//O(t*n)
void solve(){
    int test;
    cin>>test;
    while(test--){
        int n;
        cin>>n;
        string str;
        cin>>str;
        vector<int>str1;
        int maxx=n,minn=1;
        for(int i=str.size()-1;i>=0;i--){
            if(str[i]=='<'){
                str1.push_back(minn);
                minn++;
            }
            else{
                str1.push_back(maxx);
                maxx--;
            }
        }

        vecrev;

        cout<<minn<<" ";

        for(auto x:str1){
            cout<<x<<" ";
        }cout<<e;

    }
}

int32_t main(){
    ios_base::sync_with_stdio(0);cin.tie(0);cout.tie(0);
   solve();
    return 0;
}