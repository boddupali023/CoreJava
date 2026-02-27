package com.arraysprograms;

import java.util.Arrays;

public class skippingthevalue {

    public static void main(String[] args) {
        int a[] = { 10, 20, 30, 40, 50, 60 };
        int temp[] = new int[a.length];

        for (int i = 0; i < a.length; i++) {

            if (i == 0) {  
                temp[i] = a[i] + a[i + 1];
            } 
            else if (i == a.length - 1) {  
                temp[i] = a[i] + a[i - 1];
            } 
            else {  
                temp[i] = a[i - 1] + a[i + 1];
            }
        }

        System.out.println(Arrays.toString(temp));
    }
}
