it be smart to use phase change heuristics with weights that can be looked up like a table

and to precalculate the weights as much as possible during class creation (in game builder) this makes the ai as fast as possible in actual game play

training the ai is nesacary for the best heuristic values

the following might be good to use as heuristics:

*   mobility = mobilityWeight\[emptyTiles\]\*(possible moves player)/(possible moves opponent)
*   connectivity = connectivityWeight\[emptyTiles\]\*(amount of groups opponent)/(amount of groups player)
*   frontierDiscs = frontierDiscsWeight\[emptyTiles\]\*(amount of discs next to a empty tile)
*