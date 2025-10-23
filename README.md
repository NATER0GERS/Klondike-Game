Changed BasicKlondike to extend AbstractKlondike in order to reduce code duplication.
Making AbstractKlondike have every method that whitehead and basic share.
I had to change my ExtendedCard and CardModel to implement isVisible and set visible
because I had no way prior to see if the card is visible or not, and for my whitehead game
I need to make every card visible.