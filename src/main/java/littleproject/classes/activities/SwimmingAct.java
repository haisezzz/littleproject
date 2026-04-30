package littleproject.classes.activities;

import littleproject.classes.Activity;

public class SwimmingAct extends Activity{

    public SwimmingAct(int id, String name, int maxPpl, String date) {
        super(id, name, maxPpl, 50, date);
    }

    @Override
    public void performActivity() {
        System.out.println("Everyone goes swimming. Don't drown!");
    }

    @Override
    public String getDescription() {
        return ("Swimming is a water-based exercise that can be enjoyed by everyone, regardless of your age or fitness level.");
    }
}
