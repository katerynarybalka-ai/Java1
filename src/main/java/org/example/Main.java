package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main(String[] args) {
        double pricePerUnit = 25.50;
        double weightPerUnit = 0.8;
        int quantity = 4;
        boolean hasDiscount = true;
        double totalPriceForGoods = getTotalPrice(quantity, pricePerUnit);
        double totalWeightForGoods = getTotalWeight(weightPerUnit, quantity);
        double deliverySum = getDelivery(totalWeightForGoods);
        double discount = getDiscount(totalPriceForGoods, hasDiscount);
        double customsDuty = getCustomsDuty(totalPriceForGoods, hasDiscount);
        double totalAmount = getTotalAmount(totalPriceForGoods, deliverySum, discount, customsDuty);


        System.out.println("Total price for goods = " + totalPriceForGoods);
        System.out.println("Delivery sum = " + deliverySum);
        System.out.println("Customs duty = " + customsDuty);
        System.out.println("Discount = " + discount);
        System.out.println("Total amount = " + totalAmount);
    }

    public static double getTotalPrice(int quantity, double pricePerUnit) {
            return quantity * pricePerUnit;
        }

    public static double getTotalWeight(double weightPerUnit, int quantity) {
            return weightPerUnit * quantity;
        }

    public static double getDelivery(double totalWeightForGoods){
        if(totalWeightForGoods <= 2) {
            return 5;
                }
            return 12;
        }

    public static double getDiscount(double totalPriceForGoods, boolean hasDiscount) {
        if(hasDiscount && totalPriceForGoods > 50) {
            return totalPriceForGoods + 0.10;
            }
            return 0;
        }

    public static double getCustomsDuty(double totalPriceForGoods, boolean hasDiscount) {
        if (!hasDiscount && totalPriceForGoods > 100) {
            return totalPriceForGoods + 0.10;
        }
            return 0;
    }

    public static double getTotalAmount(double totalPriceForGoods, double discount, double deliverySum, double customsDuty){
        return totalPriceForGoods - discount + deliverySum + customsDuty;
    }



}
