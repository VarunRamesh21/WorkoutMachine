

public class Main {
    //saved workouts are saved in savedWorkouts when the program is running and when its booted up they are saved from the workouts.txt file.
    //the length is always 100 for this because thats the max but numWorkoutsSaved is the actual number.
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
            //this is where typeOfDay is made and it only happens when you start a workout.
            if (choice.equals("1")) {
                Workout typeOfDay = null;
                boolean choosingAWorkout = true;
                while(choosingAWorkout) {
                    IO.println("\nChoose type of day:\n1) Push Day\n2) Pull Day\n3) Leg Day\n0) Back to Main Menu");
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
                                IO.print("    Set " + (j+1) + " - ");
                                IO.print(e.getNumOfReps(j) + "x" + e.getWeightAtSet(j));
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
                                //i just used .equals to match the typed number to what i was looking for because it was easier I couldve done a switch as well.
                            Exercise chosen = null;
                            for (int i = 0; i < possibleExercisesPerDay.length; i++) {
                                if (chosenExercise.equals(String.valueOf(i + 1))) {
                                    chosen = possibleExercisesPerDay[i];
                                }
                            }
                            //this basically compares the objects by name instead of by the object
                            //this is because a new object is created every time the same exercise is done again so it would be hard to compare.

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

                            //checked to see if exercise (ex) was a real value so reps and weight can be tracked by logset later
                            // this is so we dont try to modify something thats null.
                            if (ex != null) {
                                int reps = 0;
                                while (reps < 1) {
                                    //keep asking to you get a valid number and using a try catch so it doesnt crash.
                                    try {
                                        reps = Integer.parseInt(IO.readln("Reps: ").trim());
                                        if (reps < 1) {
                                            IO.println("You must do at least 1 rep");
                                        }
                                    } catch (NumberFormatException e) {
                                        IO.println("Enter a whole number greater than 0");
                                    }
                                }

                            
                                //we have to do I set the "weight = -1" here because you can do pullups with 0 added weight
                                //its also easier to keep track if the weight is negative then its invalid.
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
                            //logset is false when the exercise is full
                            //this is so we can avoid a overflow error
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
                            //this is the save and quit and the updater is shut off first so you cant add any more data and mess up the values for the exercises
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
                            //heres 2 different shut offs workoutupdater leaves the workout screen and then running shuts everything off
                            //if you didnt have running = false you would go back to the main menu.
                            //this is a better shutoff because you have to ensure both of them are off so you can'y modify the data outside the while loop.
                            workoutUpdater = true;
                            running = false;
                        }


                } else {
                    IO.println("you may only pick 1, 2 or 3.");
                }
                    


                    } 

                    


                }
            } else if (choice.equals("2")) {
                //this reads the savedWorkouts and then you can see the nested loops
                IO.println("\n+-+-+-+-+- Progress +-+-+-+-+-");

                if (numWorkoutsSaved == 0) {
                    IO.println("you dont have any workouts saved");
                } else {
                    // this is the pr tracker after completing the mvp.
                    String[] PRName = new String[30];
                    int[] PRREPS = new int[30];
                    double[] PRWEIGHT = new double[30];
                    int NumberOfRecord = 0;

                    for (int i = 0; i < numWorkoutsSaved; i++) {
                        Workout workout = savedWorkouts[i];
                        for (int j = 0; j < workout.getExerciseCount(); j++) {
                            Exercise e = workout.getExercise(j);

                            // this is to skip exercises without any sets because the default would return INTEGER.MIN_VALUE
                            if (e.getNumberOfSets() > 0) {

                                // I wrote this because this is how we go through the workouts.txt spot will start at -1 for each workout
                                // -1 is an easy way to check if the exercise has been logged before, if updated then yes, if not then no.
                                int spot = -1;
                                for (int r = 0; r < NumberOfRecord; r++) {
                                    if (PRName[r].equals(e.getNameOfExercise())) {
                                        spot = r;
                                    }
                                }

                                if (spot == -1) {
                                    // if spot is -1 that means its the first time the exercise has been logged into the system.
                                    // this makes it easier to track the pred exercise when multiple of it has been logged
                                    PRName[NumberOfRecord] = e.getNameOfExercise();
                                    PRREPS[NumberOfRecord] = e.getMaxReps();
                                    PRWEIGHT[NumberOfRecord] = e.getMaxWeigt();
                                    NumberOfRecord++;
                                } else {
                                    //this is if the exercise has been spotted previously.
                                    if (e.getMaxReps() > PRREPS[spot]) {
                                        PRREPS[spot] = e.getMaxReps();
                                    }
                                    if (e.getMaxWeigt() > PRWEIGHT[spot]) {
                                        PRWEIGHT[spot] = e.getMaxWeigt();
                                    }
                                }
                            }
                        }
                    }

                    IO.println("\n-+- Personal Records -+-");
                    if (NumberOfRecord == 0) {
                        IO.println("No PRS");
                    } else {
                        for (int r = 0; r < NumberOfRecord; r++) {
                            IO.print(PRName[r] + " - Max reps: " + PRREPS[r]);
                            IO.println("\nMax weight: " + PRWEIGHT[r]);
                        }
                    }

                    int allSets = 0;

                    int allReps = 0;
                    double allWeight = 0;
                    // this works because i runs thru the workouts, j runs through the workout's exerses, and k runs thru the sets.
                    // then mathematical calculations are performed on these values.
                    //I made it this way because it allows for you to individually go through each of the exercises' sets and add them up.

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
