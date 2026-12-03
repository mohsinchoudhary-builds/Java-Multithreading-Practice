/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication25;

/**
 *
 * @author HP
 */
class PlayerCar extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Player Car: Position " + i);

        }
    }
}
class OpponentCar extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Opponent Car: Position " + i);

        }
    }
}
public class Main {

    public static void main(String[] args) {

        PlayerCar player = new PlayerCar();

        OpponentCar opponent = new OpponentCar();

        player.start();

        opponent.start();
    }
}