#include<bits/stdc++.h>

using namespace std;

int main()
{
    int n; //total item koto
    cin >> n;

    int value[n], weight[n]; //value hocche tk , weight hocche kg
    float ratio[n]; //per kg koto tk

    for (int i = 0; i < n; i++) {
        cin >> value[i];
    }
    for(int i=0;i<n;i++){
          cin>> weight[i];
    }
    
    for(int i=0;i<n;i++){
        ratio[i] = (float) value[i] / weight[i];
    }

    int capacity; //bag er capacity
    cin >> capacity;

    // sorting by ratio using sort logic
    sort(ratio,ratio+n,greater<int>());
    

    float profit = 0;

    for (int i = 0; i < n; i++)
    {
        if (capacity >= weight[i])
        {
            capacity = capacity - weight[i];
            profit = profit + value[i];
        }
        else
        {
            profit = profit + ratio[i] * capacity;
            break;
        }
    }

    cout << profit;
}