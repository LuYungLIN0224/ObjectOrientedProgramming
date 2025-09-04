public class StaticDisplay implements Observer,DisplayElements{
    private float maxTemp = 0.0f;
    private float minTemp = 200;
    private float tempSum= 0.0f;
    private float humSum= 0.0f;
    private float preSum= 0.0f;
    private int numReadings;
    private WeatherData weatherData;

    public StaticDisplay(WeatherData weatherData){
        this.weatherData=weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        if (numReadings==0){
            this.maxTemp=temperature;
            this.minTemp=temperature;
        }

        if (maxTemp<temperature){
            this.maxTemp=temperature;
        }
        else if (minTemp>temperature) {
            this.minTemp=temperature;
        }
        numReadings++;
        tempSum+=temperature;
        humSum+=humidity;
        preSum+=pressure;

        display();
    }

    @Override
    public void display() {
        System.out.println("Avg/Max/Min temperature = "+(tempSum/numReadings)+"/"+maxTemp+"/"+minTemp);
        System.out.println("Avg Humidity/ Avg Pressure = "+(humSum/numReadings)+" %/"+(preSum/numReadings)+" hPa");
    }
}
