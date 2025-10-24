Changed BasicKlondike to extend AbstractKlondike in order to reduce code duplication.
Making AbstractKlondike have every method that whitehead and basic share.
I had to change my ExtendedCard and CardModel to implement isVisible and set visible
because I had no way prior to see if the card is visible or not, and for my whitehead game
I need to make every card visible.

Had to change my start game to deal row by row rather than column by column, it was giving
the wrong cards in each spot, failing tests as a result.

isCardVisible was changed to actually check, my prior implementation was wrong completely
had to add parameter to pilNum because it was crashing on an out of bounds I didn't consider
