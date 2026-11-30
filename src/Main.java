import java.io.IOException;

public class Main {
    private static Workout[] savedWorkouts = new Workout[100];
    private static int numWorkoutsSaved = 0;

    public static void main(String[] args) {
        numWorkoutsSaved = WorkoutStorage.loadWorkouts(savedWorkouts);
        boolean running = true;

        while(running) {
            IO.println("\n-+-+-+-+ Welcome to the WorkoutMachine -+-+-+-+");
            IO.println("1) Start a workout");
            IO.println("2) View Progress");
            IO.println("3) Quit");
            String choice = IO.readln("> \n").trim();

            if (choice.equals("1")) {
                Workout typeOfDay = null;
                boolean choosingAWorkout = true;
                while(choosingAWorkout) {
                    IO.println("\nChoose type of day:");
                    IO.println("1) Push Day");
                    IO.println("2) Pull Day");
                    IO.println("3) Leg Day");
                    IO.println("0) Back to Main Menu");
                    String dayChoice = IO.readln("> ").trim();

                    if (dayChoice.equals("1")) {
                        typeOfDay = new Push();
                        choosingAWorkout = false;
                    } else if (dayChoice.equals("2")) {
                        typeOfDay = new Pull();
                        choosingAWorkout = false;
                    } else if (dayChoice.equals("3")) {
                        typeOfDay = new Legs();
                        choosingAWorkout = false;
                    } else if (dayChoice.equals("0")) {
                        choosingAWorkout = false;
                    } else {
                        IO.println("Your options are 0,1,2,or 3.");
                    }

                    boolean workoutUpdater;

                    if (typeOfDay == null) {
                        workoutUpdater = true;
                    } else {
                        workoutUpdater = false;
                    }

                    while (!workoutUpdater) {
                        IO.println(typeOfDay.getName() + " day");
                        if (typeOfDay.getExerciseCount() == 0) {
                            IO.println("There arent any exercises yet.");
                        }
                        for (int i = 0; i < typeOfDay.getExerciseCount(); i++) {
                            Exercise e = typeOfDay.getExercise(i);
                            IO.println((i+1) + ") " + e.getNameOfExercise());
                            for (int j = 0; j < e.getNumberOfSets(); j++) {
                                IO.println("    Set " + (j+1) + " - " + e.getNumOfReps(j) + "x" + e.getWeightAtSet(j));
                            }
                        }

                        IO.println("\n1) Add Exercise to Workout");
                        IO.println("2) Log Set & Reps");
                        IO.println("3) Save and Quit");
                        String pick = IO.readln("> \n").trim();

                        if (pick.equals("1")) {
                            Exercise[] possibleExercisesPerDay = typeOfDay.getAvailibleExercises();
                            IO.println("Choose an Exercise:");
                            for (int i = 0; i < possibleExercisesPerDay.length; i++) {
                                IO.println((i+1) + ") " + possibleExercisesPerDay[i].getNameOfExercise());
                            }
                            IO.println("0) Cancel");
                            String chosenExercise = IO.readln("> ").trim();

                            if (!chosenExercise.equals("0")) {
                            Exercise chosen = null;
                            for (int i = 0; i < possibleExercisesPerDay.length; i++) {
                                if (chosenExercise.equals(String.valueOf(i + 1))) {
                                    chosen = possibleExercisesPerDay[i];
                                }
                            }

                            boolean alreadyInList = false;
                             if (chosen != null) {
                                for (int i = 0; i < typeOfDay.getExerciseCount(); i++) {
                                    if (typeOfDay.getExercise(i).getNameOfExercise().equals(chosen.getNameOfExercise())) {
                                        alreadyInList = true;
                                    }
                                }
                            }

                            if (chosen == null) {
                                IO.println("That is not an option");
                            } else if (alreadyInList) {
                                IO.println(chosen.getNameOfExercise() + " is already in the workout.");
                            } else if (typeOfDay.addExercise(chosen)) {
                                IO.println("Added " + chosen.getNameOfExercise());
                            } else {
                                IO.println("You can only have 20 exercises in your workout, this one is full.");
                            }
                        }

                        } else if (pick.equals("2")) {
                            if (typeOfDay.getExerciseCount() == 0) {
                              IO.println("Add an exercise first");

                            } else {
                                IO.println("\nWhich exercise? (0 to cancel)");
                                for (int i = 0; i < typeOfDay.getExerciseCount(); i++) {
                                    IO.println((i + 1) + ") " + typeOfDay.getExercise(i).getNameOfExercise());
                                }
                                String choiceForExercise = IO.readln("> ").trim();
                                Exercise ex = null;
                                for (int i = 0; i < typeOfDay.getExerciseCount(); i++) {
                                    if (choiceForExercise.equals(String.valueOf(i + 1))) {
                                        ex = typeOfDay.getExercise(i);
                                    }
                                }


                            if (ex != null) {
                                int reps = 0;
                                while (reps < 1) {
                                    try {
                                        reps = Integer.parseInt(IO.readln("Reps: ").trim());
                                        if (reps < 1) {
                                            IO.println("You must do at least 1 rep");
                                        }
                                    } catch (NumberFormatException e) {
                                        IO.println("Enter a whole number greater than 0");
                                    }
                                }

                            

                           double weight = -1;
                            while (weight < 0) {
                                try {
                                    weight = Double.parseDouble(IO.readln("Weight: ").trim());
                                    if (weight < 0) {
                                        IO.println("the weight must be positive");
                                    }
                                } catch (NumberFormatException e) {
                                    IO.println("Enter a real number");
                                }
                            }

                            if (ex.logSet(reps, weight)) {
                                IO.println("you logged " + reps + " x " + weight + " for " + ex.getNameOfExercise() + ".");
                            } else {
                                IO.println("you cant log more than 20 sets for " + ex.getNameOfExercise());
                            }

                        
                            } else if (!choiceForExercise.equals("0")) {
                                IO.println("That isn't an option");
                            }
                        }
                    } else if (pick.equals("3")) {

                         if (typeOfDay.getExerciseCount() == 0) {
                            IO.println("you cant save anything add an exercise");
                        } else if (numWorkoutsSaved >= savedWorkouts.length) {

                            IO.println("the workout list thats saved is full (" + savedWorkouts.length + " max)");

                        } else {
                            savedWorkouts[numWorkoutsSaved] = typeOfDay;
                            numWorkoutsSaved++;
                            try {
                                WorkoutStorage.save(savedWorkouts, numWorkoutsSaved);
                                IO.println("Saved");
                            } catch (Exception e) {
                                IO.println("Could not save");
                                
                            }
                            workoutUpdater = true;
                            running = false;
                        }


                } else {
                    IO.println("you may only pick 1, 2 or 3.");
                }
                    


                    } 

                    


                }
            } else if (choice.equals("2")) {

                IO.println("\n+-+-+-+-+- Progress +-+-+-+-+-");
                if (numWorkoutsSaved == 0) {
                    IO.println("you dont have any workouts saved");
                } else {
                    int allSets = 0;

                    int allReps = 0;
                    double allWeight = 0;

                    for (int i = 0; i < numWorkoutsSaved; i++) {
                        Workout workout = savedWorkouts[i];
                        int sets = 0;
                        int reps = 0;
                        double weight = 0;

                        IO.println("\nWorkout " + (i + 1) + ": " + workout.getName() + " Day");
                        for (int j = 0; j < workout.getExerciseCount(); j++) {
                            Exercise e = workout.getExercise(j);
                            IO.println((j + 1) + ". " + e.getNameOfExercise());
                            for (int k = 0; k < e.getNumberOfSets(); k++) {
                                IO.println("     Set " + (k + 1) + " - " + e.getNumOfReps(k) + "x" + e.getWeightAtSet(k));
                                sets++;
                                reps += e.getNumOfReps(k);
                                weight += e.getNumOfReps(k) * e.getWeightAtSet(k);
                            }
                        }
                        IO.println(String.format("  Day totals: %d sets, %d reps, %.1f total weight lifted", sets, reps, weight));

                        allSets += sets;
                        allReps += reps;
                        allWeight += weight;
                    }

                    IO.println("\n-+-+-+-+-+-+-+-+-+-+-+-+");
                    IO.println(String.format("ALL TIME: %d workouts, %d sets, %d reps, %.1f total weight lifted",
                            numWorkoutsSaved, allSets, allReps, allWeight));
                }
                
                
            } else if (choice.equals("3")) {
               
                running = false;
            } else {
                IO.println("Please enter 1, 2, or 3.");
            }
        }
        IO.println("Goodbye!");
    }
        
    
    
}
