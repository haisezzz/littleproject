package littleproject.classes.activities;

import littleproject.classes.Activity;

public class YogaAct extends Activity{

    public YogaAct(int id, String name, int maxPpl, String date) {
        super(id, name, maxPpl, 60, date);
    }

    @Override
    public void performActivity() {
        System.out.println("Performing Yoga. Focus on your breathing...");
    }

    @Override
    public String getDescription() {
        return ("Yoga is a physical and mental practice that combines the practice of breathing, yoga postures, and meditation.");
    }
}
