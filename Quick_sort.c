#include <stdio.h>
#include<conio.h>
#define size 20
void main()
{
    int a[size],i,n;
    clrscr();
    printf("enter size of an array:");
    scanf("%d",&n);
    printf("enter array elements:");
    for(i=1;i<=n;i++)
    {
        scanf("%d",&a[i]);
    }
    Quick_sort(&a,1,n);
    printf("elements in sorted order:");
    for(i=1;i<=n;i++)
    {
        printf("%d\t",&a[i]);
    }
    getch();
}
Quick_sort(int *a,int first,int last)
{
int loc;
if(first<last)
{
    partition(a,first,last,&loc);
    Quick_sort(a,first,loc-1);
    Quick_sort(a,loc+1,last);
}
}
partition(int a[],int first, int last,int *loc)
{
    int left,right,pivot,temp;
    left=first;
    right=last+1;
    pivot=a[left];
    while(left<right)
    {
        do{
            left=left+1;
        }
        while(a[left]<pivot)
        
            do{
                right=right-1;

            }
            while(a[right]>pivot)
            if(left<right)
            {
                temp=a[left];
                a[left]=a[right];
                a[right]=temp;
            }
    }
    * loc=right;
    temp=a[first];
    a[first]=a[right];
    a[right]=temp;
