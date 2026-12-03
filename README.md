# Deli-Licious

This app is a POS system for a sandwich shop.
It allows the user to order sandwiches, chips, and drinks.

## Features

- A user can order custom-made sandwiches, as well as chips and drinks.
- Upon checkout the user's total and order will be displayed where they can save the receipt of said order.

## How to run it

1. Clone the repository and open it in IntelliJ
2. Run App.java`
3. Type 1 to start your order or 0 to exit program
4. Enter desired choice from 1-3 to add to order
5. Once items are added user can enter 4 to checkout and save receipt

## Screen Map

```text
main
 └── runHomeScreen()
       │
       ├── 1) New Order  → runOrderScreen()
       │                    │
       │                    ├── 1) Add Sandwich → runSandwichScreen(order)
       │                    │                      │
       │                    │                      ├── runSandwichSizeScreen(sandwich)
       │                    │                      ├── runBreadScreen(sandwich)
       │                    │                      ├── runMeatsScreen(sandwich)
       │                    │                      ├── runCheeseScreen(sandwich)
       │                    │                      ├── runRegularToppingsScreen(sandwich)
       │                    │                      ├── runSaucesScreen(sandwich)
       │                    │                      ├── runToastedScreen(sandwich)
       │                    │                      ├── runSidesScreen(sandwich)
       │                    │                      │
       │                    │                      └── order.addSandwich(sandwich)
       │                    │
       │                    ├── 2) Add Drink → runDrinkScreen(order)
       │                    │                    │
       │                    │                    ├── Get drink size
       │                    │                    ├── Get drink flavor
       │                    │                    └── order.addDrink(drink)
       │                    │
       │                    ├── 3) Add Chips → runChipsScreen(order)
       │                    │                    │
       │                    │                    ├── Get chip type
       │                    │                    └── order.addChips(chips)
       │                    │
       │                    ├── 4) Checkout → runCheckoutScreen(order)
       │                    │                    │
       │                    │                    ├── Display order
       │                    │                    ├── Calculate total
       │                    │                    ├── Confirm or Cancel?
       │                    │                    │
       │                    │                    ├── Yes → receiptWriter.saveReceipt(order)
       │                    │                    │
       │                    │                    └── No → Cancel order
       │                    │
       │                    └── 0) Cancel Order → Return to Home
       │
       └── 0) Exit
```

## Screenshots

![The home screen](images/deli-home-screen.png)

![The order screen](images/deli-order-screen.png)

![The sandwich screen](images/deli-sandwich-screen.png)

![The drinks screen](images/deli-drink-screen.png)

![The chips screen](imagees/deli-chips-screen.png)

![The checkout screen](images/deli-checkout-screen.png)

## Interesting code

I am proud of this piece of code because I was able to use Java streams like .reduce() and .map() which we just recently learned. 

```java
 public BigDecimal calculateTotal() {
    BigDecimal drinksTotal = drinks.stream()
            .map(Drink::getPrice)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

    BigDecimal sandwichTotal = sandwiches.stream()
            .map(Sandwich::getPrice)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

    BigDecimal chipsTotal = chips.stream()
            .map(Chips::getPrice)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

    return drinksTotal.add(sandwichTotal.add(chipsTotal));
}
```

## Author

JohnPaul Morris, Year Up Java Academy