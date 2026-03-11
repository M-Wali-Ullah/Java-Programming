import java.text.DecimalFormat;

public class calculateFinalCost_12 {
    /*
    12. Given a paragraph:

    A Core i7 laptop price is 85000 tk and a gaming mouse price is 2500 tk. If I buy the laptop and 1 piece of mouse, what will be my total cost after giving 15% discount?
    Extract the digits and calculate the final cost after the discount.

    ✅ Output: 74,375 tk
     */

    public static void main(String[] args) {
        String paragraph = "A Core i7 laptop price is 85000 tk and a gaming mouse price is 2500 tk. If I buy the laptop and 1 piece of mouse, what will be my total cost after giving 15% discount? Extract the digits and calculate the final cost after the discount.";
        String cleanParagraph = paragraph.replaceAll("[^\\d]", " ").trim().replaceAll(" +", " ");
        String[] digits = cleanParagraph.split(" ");

        Double laptopPrice = Double.parseDouble(digits[1]);
        Double mousePrice = Double.parseDouble(digits[2]);
        Double discountPercentage = Double.parseDouble(digits[4]);

        Double subTotal = laptopPrice + mousePrice;
        DecimalFormat decimalFrmt = new DecimalFormat("#,###.##");
        Double discountAmount = subTotal * (discountPercentage / 100);
        Double total = subTotal - discountAmount;
        String formatedTotal = decimalFrmt.format(total);
        System.out.println(formatedTotal + " tk");
    }
}
