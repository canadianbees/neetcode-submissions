/* The knows API is defined in the parent class Relation.
      boolean knows(int a, int b); */



// candidate should not know anybody

/*

     0  1  2  3
  0 [0, 0, 1, 0]  // Person 0 knows person 2
  1 [0, 0, 1, 0]  // Person 1 knows person 2
  2 [0, 0, 0, 0]  // Person 2 knows nobody (celebrity)
  3 [0, 0, 1, 0]  // Person 3 knows person 2

*/
public class Solution extends Relation {
    public int findCelebrity(int n) {
        int candidate = 0;

        for(int person = 1; person < n; person++){

            if(knows(candidate, person)){
                candidate = person;
            }
        }


        for(int person = 0; person < n; person++){

            if(person == candidate){
                continue;
            }


            if(knows(candidate,person) || !knows(person,candidate)){
                return -1;
            }



        }



    return candidate;
 
    }
}
