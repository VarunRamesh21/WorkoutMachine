import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;

public class WorkoutStorage {
    //This basically rewrites the entire workouts.txt after a set is completed and saved.
    //it declares throwing IOException 
    
    public static void save(Workout[] workouts, int count) {
        //using try catches because if theres an error it would close automatically
        try (PrintWriter out = new PrintWriter(new FileWriter("workouts.txt"))) {

            for (int i = 0; i < count; i++) {
                Workout workout = workouts[i];
                //this makes a blank line between workouts but not the first workout.
                if (i > 0) {
                    out.println();
                }
                out.println("Workout: " + workout.getName() + " Day");
                for (int j = 0; j < workout.getExerciseCount(); j++) {
                    Exercise e = workout.getExercise(j);
                    out.println("Exercise " + (j + 1) + " - " + e.getNameOfExercise());
                    for (int k = 0; k < e.getNumberOfSets(); k++) {

                        out.println("Set " + (k + 1) + " - " + e.getNumOfReps(k) + "x" + e.getWeightAtSet(k));
                    }
                }
            }
            out.close();
        } catch (Exception e) {

        }
    }
    //this reads the file into the array and returns the number of workouts loaded into the array
    //this might not be the best way but it allows me to rerun to get the current workout and exercises.
    // as in it reads the file from top to bottom. 
    //this is because it needs to survive closing the program and if you have thing like null line or you dont know a workout name it wont crah
    //but you lowkey cant edit it manually because if you mess something it can crash when read.
    public static int loadWorkouts(Workout[] workouts) {
        int count = 0;
        File f = new File("workouts.txt");
        if (!f.exists()) {
            return 0;
        }
        else {
            try {
                BufferedReader br = new BufferedReader(new FileReader("workouts.txt"));
                Workout workout = null;
                Exercise exercise = null;
                String workoutLine = br.readLine();
                while (workoutLine != null) {
                    workoutLine = workoutLine.trim();
                    if (workoutLine.startsWith("Workout:")) {
                        String nameOfDay = workoutLine.substring("Workout:".length()).trim();
                        if (nameOfDay.endsWith(" Day")) {
                            nameOfDay = nameOfDay.substring(0, nameOfDay.length() - 4).trim();
                        }
                        workout = MakeANewDay(nameOfDay);
                        exercise = null;
                        if (workout != null) {
                            if (count < workouts.length) {
                                workouts[count] = workout;
                                count++;
                            } else {
                                workout = null;
                            }
                        }

                    } else if (workoutLine.startsWith("Exercise")) {
                        if (workout != null && (workoutLine.indexOf("-") > 0)) {
                            exercise = new Exercise(workoutLine.substring(workoutLine.indexOf("-") + 1).trim());
                            workout.addExercise(exercise);

                        }
                    } else if (workoutLine.startsWith("Set")) {
                        if (exercise != null && (workoutLine.indexOf("-") >= 0) ) {
                            String lineOfTheSetxReps = workoutLine.substring(workoutLine.indexOf("-") + 1).trim(); 
                            int xSymbolForSet = lineOfTheSetxReps.indexOf('x');

                            if (xSymbolForSet > 0 ) {
                                try {
                                    int reps = Integer.parseInt(lineOfTheSetxReps.substring(0, xSymbolForSet));
                                    double weight = Double.parseDouble(lineOfTheSetxReps.substring(xSymbolForSet + 1));
                                    exercise.logSet(reps, weight);
                                } catch (Exception e) {

                                }
                            }


                        }

                    }
                    workoutLine = br.readLine();
                }
                br.close();

            } catch (Exception e) {
                IO.println("Can't read workouts.txt");
            }
            return count;
        }
        
    }
    //this is just a helper for the load function so if theres a pull workout it makes a pull object to be updated.
    public static Workout MakeANewDay(String workout) {
        if (workout.equals("Push")) {
            return new Push();
        } else if (workout.equals("Pull")) {
            return new Pull();
        } else if (workout.equals("Legs")) {
            return new Legs();
        }
        return null;

    }



}
