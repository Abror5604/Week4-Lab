public class temperatureAnalyze {
    private String location;
    private double reading=0;

    temperatureAnalyze(String location, double reading){
        this.location = location;
        this.reading = reading;
    }

    String getLocation(){
        return this.location;
    }

    double setReading(double newReading){
        if(newReading < 50 && newReading > -50){
            this.reading = newReading; //
        }
        else{
            return 0;
        }
        return this.reading;
    }
}