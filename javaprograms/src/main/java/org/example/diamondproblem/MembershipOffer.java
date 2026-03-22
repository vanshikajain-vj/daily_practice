package org.example.diamondproblem;

public interface MembershipOffer {
    default void applyDiscount(){
        System.out.println("Membership offer applied");
    }
}
