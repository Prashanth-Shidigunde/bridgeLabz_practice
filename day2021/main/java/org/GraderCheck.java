package org;

public class GraderCheck {
    public char determine(int grade) throws Exception {
        if(grade<0){
            throw new Exception("Number grade cannot less than zero");
        }
        else if (grade<60){
            return 'F';
        }
        else if(grade<70){
            return  'D';
        }
        else if (grade<80) {
            return 'C';
        } else if (grade<90) {
            return 'B';
        }
        else{
            return 'A';
        }

    }
}
