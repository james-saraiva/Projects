public class Lasagna {
    
    public int expectedMinutesInOven(){
        return 40;
    }
    
    public int remainingMinutesInOven(int actualminutes){
        var totalmin = 0;
        totalmin = expectedMinutesInOven();
        return totalmin - actualminutes;
    }

    public int preparationTimeInMinutes(int layers){
        var spenttime = 0;
        spenttime = layers * 2;
        return spenttime;
    }

    public int totalTimeInMinutes(int layers, int actualmin){
        var totalmin = 0;

        totalmin = preparationTimeInMinutes(layers);

        return totalmin + actualmin;
    }
}
