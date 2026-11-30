package cube3x3;

import java.util.EnumMap;

final public class Cube3x3 extends EnumMap<Facelet, Axis> {
    final private EnumMap<Facelet, Axis>[][][] cubelet;
    
    private Cube3x3(EnumMap<Facelet, Axis>[][][] cubelet) {
        super(Facelet.class);
        
        this.cubelet = cubelet;
    }
    
    public void rotate(Axis axis, Side side, Index[] layers, Rotation rotation) {
        Axis vertical = axis.getVertical(side);
        Axis horizontal = axis.getHorizontal(side);
        
        Index[] index = new Index[Axis.values().length];

        for (Index layer : layers) {        
            index[axis.ordinal()] = layer;

            EnumMap<Facelet, Axis>[][] cubelet = new EnumMap[Axis.INDEX.length][Axis.INDEX.length];

            for (Index row : Axis.INDEX) {
                for (Index column : row == Index.CENTER ? Side.values() : Axis.INDEX) {
                    index[vertical.ordinal()] = row;
                    index[horizontal.ordinal()] = column;

                    cubelet[row.getValue()][column.getValue()] = this.cubelet[index[Axis.x.ordinal()].getValue()][index[Axis.y.ordinal()].getValue()][index[Axis.z.ordinal()].getValue()];
                }
            }

            for (Index row : Axis.INDEX) {
                for (Index column : row == Index.CENTER ? Side.values() : Axis.INDEX) {
                    for (Facelet facelet : cubelet[row.getValue()][column.getValue()].keySet()) {
                        if (cubelet[row.getValue()][column.getValue()].get(facelet) == vertical) {
                            cubelet[row.getValue()][column.getValue()].put(facelet, horizontal);
                        } else if (cubelet[row.getValue()][column.getValue()].get(facelet) == horizontal) {
                            cubelet[row.getValue()][column.getValue()].put(facelet, vertical);
                        }
                    }

                    index[horizontal.ordinal()] = rotation.getColumn(row);
                    index[vertical.ordinal()] = rotation.getRow(column);

                    this.cubelet[index[Axis.x.ordinal()].getValue()][index[Axis.y.ordinal()].getValue()][index[Axis.z.ordinal()].getValue()] = cubelet[row.getValue()][column.getValue()];
                }
            }
        }
    }
    
    public static EnumMap<Facelet, Axis>[][][] getCube(Facelet[][] facelet) {
        EnumMap<Facelet, Axis>[][][] cubelet = new EnumMap[Axis.INDEX.length][Axis.INDEX.length][Axis.INDEX.length];
        
        cubelet[Index.CENTER.getValue()][Index.CENTER.getValue()][Index.CENTER.getValue()] = new Cube3x3(cubelet);
        
        for (Index x : Axis.INDEX) {
            for (Index y : Axis.INDEX) {
                for (Index z : x == Index.CENTER && y == Index.CENTER ? Side.values() : Axis.INDEX) {
                    Index[] index = {x, y, z};
                    
                    cubelet[x.getValue()][y.getValue()][z.getValue()] = new EnumMap(Facelet.class);
                    
                    for (Axis axis : Axis.values()) {
                        if (index[axis.ordinal()] instanceof Side) {
                            cubelet[x.getValue()][y.getValue()][z.getValue()].put(facelet[axis.ordinal()][((Side) index[axis.ordinal()]).ordinal()], axis);
                        }
                    }
                }
            }
        }

        return cubelet;
    }    
}
