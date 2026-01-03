package package1;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Solution {
    public static String evenSequence() {
        Scanner scanner = new Scanner(System.in);
        Deque<Integer> queue = new ArrayDeque<>(); //двух сторонняя очередь
        StringBuilder builder = new StringBuilder();

        while(scanner.hasNextInt()){
            scanner.nextInt();
            if(scanner.hasNext() && scanner.hasNextInt()){
                queue.push(scanner.nextInt());

            }

        }
        for(Integer i:queue){
            builder.append(i +" ");
        }
        return builder.toString();



    }
}
