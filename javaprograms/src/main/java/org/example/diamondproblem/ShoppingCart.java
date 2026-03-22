package org.example.diamondproblem;

public class ShoppingCart implements FestivalOffer,MembershipOffer{


    @Override
    public void applyDiscount() {
        System.out.println("Applying both festival and memebership discounts");
    }
}
