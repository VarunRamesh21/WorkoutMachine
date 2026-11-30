public class Workout {
    
    private String nameOfWorkout;
    private Exercise[] chosenExercise = new Exercise[20];
    private Exercise[] availibleExercisesPerDay;
    private int exerciseCount = 0;

    public Workout(String nameOfWorkout, Exercise[] availible) {
        this.nameOfWorkout = nameOfWorkout;
        availibleExercisesPerDay = availible;
    }


    public String getName() {
        return nameOfWorkout;
    }

    public int getExerciseCount() {
        return exerciseCount;
    }

    public Exercise getExercise(int index) {
        return chosenExercise[index];
    }
//this returns the real array but it's fine because each new workout day (push pull or legs) makes a new array of exercise objects so they dont share sets.
    public Exercise[] getAvailibleExercises() {
        return availibleExercisesPerDay;
    }

    //made this a boolean so it can show a message in the main class. also strictly only 20 exercises in a workout.
    public boolean addExercise(Exercise e) {
        if (exerciseCount >= 20) {
            return false;
        }
        else {
            chosenExercise[exerciseCount] = e;
            exerciseCount++;
            return true;
        }
    }
}
