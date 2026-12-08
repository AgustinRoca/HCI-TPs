package ar.edu.itba.houseitba.Classes.Routines;

import com.google.gson.annotations.SerializedName;

public class ExecuteRoutineResponse {
    @SerializedName("result")
    public Object[] result; // One result per action, of any type (boolean, number, string...)

    @SerializedName("routineId")
    public String id;
}
