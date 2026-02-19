package com.GLA.Inheritencee;
class Runner
{


    public static void main (String[]args){
    System.out.println("Father");
    Dog a2 = new Dog();
    a2.Sound();
    a2.Walk();

    System.out.println("Child");
    Puppy a3 = new Puppy();
    a3.Cute();
    a3.Walk();
    a3.Sound();
}
}

