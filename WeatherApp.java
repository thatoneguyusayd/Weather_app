import java.util.ArrayList;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import weather.Period;
import weather.WeatherAPI;

public class WeatherApp extends Application {
    private Stage primaryStage;
    
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Weather App");
        showTodayWeatherScene();
    }
    
    private void showTodayWeatherScene() {
        ArrayList<Period> forecast = WeatherAPI.getForecast("LOT", 77, 70);
        if (forecast == null) {
            throw new RuntimeException("Forecast did not load");
        }
        
        Label locationLabel = new Label("Chicago, IL");
        locationLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label highTempLabel = new Label("High: " + Math.max(forecast.get(0).temperature, forecast.get(1).temperature) + "°");
        Label lowTempLabel = new Label("Low: " + Math.min(forecast.get(0).temperature, forecast.get(1).temperature) + "°");
        
        HBox tempBox = new HBox(20, highTempLabel, lowTempLabel);
        tempBox.setAlignment(Pos.CENTER);

        Image weatherImage = new Image(forecast.get(0).icon, 100, 100, true, true);
        ImageView weatherImageView = new ImageView(weatherImage);

        Label tempLabel = new Label(forecast.get(0).temperature + "°");
        tempLabel.setStyle("-fx-font-size: 50px; -fx-font-weight: bold;");
        Label forecastLabel = new Label(forecast.get(0).shortForecast);
        forecastLabel.setStyle("-fx-font-size: 18px;");

        Button switchButton = new Button("3-Day Forecast");
        
        switchButton.setOnAction(e -> showThreeDayForecastScene());

        VBox layout = new VBox(10, locationLabel, tempBox, weatherImageView, tempLabel, forecastLabel, switchButton);
        layout.setAlignment(Pos.CENTER);
        Scene scene = new Scene(layout, 400, 500);
        
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void showThreeDayForecastScene() {
        ArrayList<Period> forecast = WeatherAPI.getForecast("LOT", 77, 70);
        if (forecast == null) {
            throw new RuntimeException("Forecast did not load");
        }
        
        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);
        
        for (int i = 0; i < 6; i += 2) {  
            layout.getChildren().add(new Label(forecast.get(i).name + ": " + forecast.get(i).temperature + "°"));
            layout.getChildren().add(new Label("Precipitation: " + forecast.get(i).probabilityOfPrecipitation.value + "%"));
        }
        
        Button backButton = new Button("Today's Weather");
        backButton.setOnAction(e -> showTodayWeatherScene());
        layout.getChildren().add(backButton);
        
        Scene scene = new Scene(layout, 400, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
