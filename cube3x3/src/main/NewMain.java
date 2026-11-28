package main;

import cube3x3.Axis;
import cube3x3.Cube3x3;
import cube3x3.Facelet;
import cube3x3.Index;
import cube3x3.Side;
import java.util.EnumMap;

public class NewMain {
    final private static int[][] VIEW = {{1, 2}, {1, 0}, {2, 1}};
    
    public static void toScreen(EnumMap<Facelet, Axis>[][][] cubelet) {
        Facelet[][][][] facelet = new Facelet[Axis.values().length][Side.values().length][Axis.INDEX.length][Axis.INDEX.length];
        
        for (Index x : Axis.INDEX) {
            for (Index y : Axis.INDEX) {
                for (Index z : Axis.INDEX) {
                    Index[] index = {x, y, z};
                    
                    cubelet[x.getValue()][y.getValue()][z.getValue()].keySet().forEach(color -> {
                        Axis axis = cubelet[x.getValue()][y.getValue()][z.getValue()].get(color);
                        Side side = (Side) index[axis.ordinal()];
                        
                        int row = index[axis.getVertical(side).ordinal()].getValue();
                        int column = index[axis.getHorizontal(side).ordinal()].getValue();
                        
                        facelet[axis.ordinal()][side.ordinal()][new int[] {row, 2 - column, 2 - row}[VIEW[axis.ordinal()][side.ordinal()]]][new int[] {column, row, 2 - column}[VIEW[axis.ordinal()][side.ordinal()]]] = color;
                    });
                }
            }
        }
        
        for (int row = 0; row < 3; row++) {
            System.out.println("   " + " " + facelet[1][1][row][0] + facelet[1][1][row][1] + facelet[1][1][row][2]);
        }
        
        for (int row = 0; row < 3; row++) {
            System.out.print("" + facelet[0][0][row][0] + facelet[0][0][row][1] + facelet[0][0][row][2]);
            System.out.print(" " + facelet[2][1][row][0] + facelet[2][1][row][1] + facelet[2][1][row][2]);
            System.out.print(" " + facelet[0][1][row][0] + facelet[0][1][row][1] + facelet[0][1][row][2]);
            System.out.println(" " + facelet[2][0][row][0] + facelet[2][0][row][1] + facelet[2][0][row][2]);
        }
        
        for (int row = 0; row < 3; row++) {
            System.out.println("   " + " " + facelet[1][0][row][0] + facelet[1][0][row][1] + facelet[1][0][row][2]);
        }
    }
    
    public static void main(String[] args) {
        EnumMap<Facelet, Axis>[][][] cube = Cube3x3.getCube(Facelet.RYB);
        
//        ((Cube3x3) cube[1][1][1]).rotate(Axis.x, Side.MIN, new Index[] {Side.MIN}, Rotation.CLOCKWISE);

        toScreen(cube);
    }
    
}
