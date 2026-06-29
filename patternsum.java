import java.util.*;
class patternsum{
public static void main(String[] args){
/*
for(int i=4;i>=1;i--){
for(int j=1;j<=i;j++){
System.out.print(i+" ");
}
System.out.println();
}
*/
int sum = 0;
for(int i=4;i>=1;i--){
for(int j=1;j<=i;j++){
System.out.print(j+" ");
sum = sum + j;
}
System.out.println();
}
System.out.println(sum);
}}

