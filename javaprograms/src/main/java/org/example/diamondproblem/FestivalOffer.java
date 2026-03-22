package org.example.diamondproblem;

public interface FestivalOffer {
    default void applyDiscount(){
        System.out.println("Festival discount applied");
    }
}
