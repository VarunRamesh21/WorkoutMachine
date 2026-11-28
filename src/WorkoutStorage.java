import java.io.FileWriter;
import java.io.PrintWriter;

public class WorkoutStorage {
    
    public static void save(Workout[] workouts, int count) {
        try (PrintWriter out = new PrintWriter(new FileWriter("workouts.txt"))) {

            for (int i = 0; i < count; i++) {
                Workout workout = workouts[i];
                if (i > 0) {
                    out.println();
                }
                out.println("Workout: " + workout.getName() + " Day");
                for (int j = 0; j < workout.getExerciseCount(); j++) {
                    Exercise e = workout.getExercise(i);
                    out.println("Exercise " + (i + 1) + " - " + e.getNameOfExercise());
                    for (int k = 0; k < e.getNumOfReps(i); k++) {

                        out.println("Set " + (k + 1) + " - " + e.getNumOfReps(k) + "x" + e.getWeightAtSet(k));
                    }
                }
            }
            out.close();
        } catch (Exception e) {

        }
        

    }
}
