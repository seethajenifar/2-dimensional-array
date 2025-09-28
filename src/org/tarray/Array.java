package org.tarray;
public class Array {
public static void main(String[] args) {
int a[][]=new int[2][3];	
a[0][0]=10;
a[0][1]=20;
a[0][2]=30;
a[1][0]=40;
a[1][1]=50;
a[1][2]=60;


int b[][]= {{10,20,30,40,50,60}};
System.out.println(a.length);
System.out.println(a[1].length);


for (int i = 0; i < b.length; i++) {
	
for (int j = 0; j < b.length; j++) {
	
System.out.println(a);

System.out.println(a[0]);

System.out.println(a[0][2]);
}}
for (int []x:a) {
for(int y:x) {
System.out.println(y);
	}
	}}}