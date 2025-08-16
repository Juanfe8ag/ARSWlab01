/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.eci.arsw.threads;

/**
 *
 * @author hcadavid
 */
public class CountThreadsMain {
    public static void main(String a[]) {

        CountThread count1 = new CountThread();
        CountThread count2 = new CountThread();
        CountThread count3 = new CountThread();

        count1.counting(0, 99);
        count2.counting(99, 199);
        count3.counting(200, 299);

        count1.run();
        count2.run();
        count3.run();
    }
}
