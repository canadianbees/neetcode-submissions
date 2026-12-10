



/*

[0, 0 ,0 ,0 ,0 ,0, 0]
[0, 0 ,0 ,0 ,0 ,0, 0]
[0, 0 ,0 ,^ ,0 ,0, 0]
[0, 0 ,0 ,0 ,0 ,0, 0]
[0, 0 ,0 ,0 ,0 ,0, 0]


*/


class Solution {
    public boolean isRobotBounded(String instructions) {


        /*
        north = y_pos++
        south = y_pos--
        east = x_pos++
        west = x_pos--
        */

        Map<Character, int[]> MOVEMENT = Map.of(
            'N', new int[]{0, 1},
            'S', new int[]{0, -1},
            'E', new int[]{1, 0},
            'W', new int[]{-1, 0}
        );

        Map<Integer, Character> DIRECTIONS = Map.of(
            0, 'N',
            360, 'N',
            -360, 'N',
            180, 'S',
            -180, 'S',
            90, 'E',
            -270, 'E',
            -90, 'W',
            270, 'W'
        );

        if(!instructions.contains("G")){
            return true;
        }

        int x_pos = 0;
        int y_pos = 0;
        int degree = 0;
        char current_direction = 'N';

       for(char command: instructions.toCharArray()){

           switch(command){
            case 'G':

               int[] delta = MOVEMENT.get(current_direction);
                x_pos += delta[0];
                y_pos += delta[1];
               System.out.println(x_pos);
                System.out.println(y_pos);
                break;


            case 'L':
                degree -= 90;
                if(degree < -360){
                    degree +=360;
                }
                current_direction = DIRECTIONS.get(degree);
                break;

            case 'R':
                degree += 90;
                if(degree > 360){
                    degree -=360;
                }
                System.out.println(degree);
                current_direction = DIRECTIONS.get(degree);
                break;

            default:
                continue;

           }
       }

        if(x_pos == 0 && y_pos == 0){
            return true;
        }

       switch(current_direction){

        case 'N':
            return false;

        case 'E':
            return true;

        case 'S':
            return true;

        case 'W':
            return true;

        default:
            break;

       }

       return false;

    }
}
