public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        return 40;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int actualminutes){
        var totalmin = 0;
        totalmin = expectedMinutesInOven();
        return totalmin - actualminutes;
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layers){
        var spenttime = 0;
        spenttime = layers * 2;
        return spenttime;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int layers, int actualmin){
        var totalmin = 0;

        totalmin = preparationTimeInMinutes(layers);

        return totalmin + actualmin;
    }
}
