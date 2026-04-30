# Dungeon analysis

Code at: [Dungeon](https://github.com/gigamonkey/dungeon)

The main method is in Dungeon.java. It allows an input stream besides System.in to be specified via the terminal. It instantiates a Dungeon, Player, and Room instance. Dungeon manages the game. 

Looks like Maze.build() does A LOT. Maybe too much. Defining an anonymous class inside a function seems like maybe not the best approach in general, especially when the anonymous class is that big. It looks to me like the closure / anonymous subclassing combo is a suboptimal way to share information. I believe that Peter Seibel once said that a good function should do only one thing. 

Speaking of nested classes, Thing.Furniture, et al. I'm assuming that that also leverages lexical scope in order to achieve... something? I also can't help but question naming a class 'Thing'. It's one of those superclasses that has a few different subclasses that model largely different things, but have quite a bit of shared behavior which justifies the subclass / superclass relationship, except that it still needs a name, so it ends up with a generic and unhelpful name like 'Thing'. I guess the alternative is something like 'DungeonThing', which isn't really any better because it's already in a package composed entirely of things related to a dungeon. 

