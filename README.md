# Rubiks-Cube-3x3
Java Rubiks Cube (3x3) Framework.

Package cube3x3: classes for a functional, minimal Rubiks Cube.

A cube has 3 axis with 2 sides (3x2=6 faces). An axis has 3 layers (Index), a side is also a layer index -> Index is an interface. 
To keep it so realistic as possible a cube contains of 27 (3x3x3) cubelets, 26 on the outside rotating, and 1 in the middle (Cube3x3) doing that rotation.
A rotating cubelet has 1-3 facelets, every facelet has it's orientation (Axis), that can change per rotation. Therefor a cublet is an EnumMap<Facelet, Axis>.
To keep the cube as neutral and widely useable (graphic (3d), scrambler, solver etc) axis and side are used for rotations instead of face.

Classes:

-enum Axis -> x, y, z

-enum Side implements Index-> MIN, PLUS
                              
                              getValue() (Index)

-interface Index -> getValue()

-enum Rotation -> CLOCKWISE, COUNTER_CLOCKWISE (row and column rotation)

-enum Facelet -> O, W, G, R, Y, B

-class Cube3x3 -> rotate(Axis, Side, Index[], Rotation)
                -> static getCube(Facelet[3][2]) returns cubelet[3][3][3]
