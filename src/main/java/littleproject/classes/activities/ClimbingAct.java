package littleproject.classes.activities;

import littleproject.classes.Activity;

public class ClimbingAct extends Activity {
    
    public ClimbingAct(int id, String name, int maxPpl, String date) {
        super(id, name, maxPpl, 70, date);
    }


    @Override
    public void performActivity() {
        System.out.println("Let's go climbing. Watch your step!");
    }

    @Override
    public String getDescription() {
        return "Climbing is a physically demanding activity focusing on strength and balance.";
    }
}