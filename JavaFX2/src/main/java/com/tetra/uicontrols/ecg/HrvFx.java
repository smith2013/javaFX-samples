package com.tetra.uicontrols.ecg;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class HrvFx extends Application {

    private LineChart<Number, Number> chart;
    private Label result = new Label("RR 파일을 열어주세요.");

    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage stage) {
        Button openBtn = new Button("RR 파일 열기");
        openBtn.setOnAction(e -> loadAndCalc(stage));

        chart = new LineChart<>(new NumberAxis(), new NumberAxis());
        chart.setTitle("심박수 시계열");

        VBox root = new VBox(10, openBtn, result, chart);
        root.setStyle("-fx-padding:15");
        stage.setScene(new Scene(root, 800, 600));
        stage.setTitle("JavaFX HRV 분석기");
        stage.show();
    }

    private void loadAndCalc(Stage stage) {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("RR 파일", "*.txt"));
        var file = fc.showOpenDialog(stage);
        if (file == null) return;

        try {
            List<Integer> rr = Files.lines(file.toPath())
                                    .filter(l -> l.contains(" N"))
                                    .map(l -> Integer.parseInt(l.trim().split("\\s+")[1]))
                                    .collect(Collectors.toList());

            double mean = rr.stream().mapToInt(Integer::intValue).average().orElse(0);
            double sdnn = Math.sqrt(
                    rr.stream().mapToDouble(i -> Math.pow(i - mean, 2)).average().orElse(0));
            double rmssd = Math.sqrt(
                    IntStream.range(1, rr.size())
                             .mapToDouble(i -> Math.pow(rr.get(i) - rr.get(i - 1), 2))
                             .average().orElse(0));
            long pnn50 = IntStream.range(1, rr.size())
                                  .filter(i -> Math.abs(rr.get(i) - rr.get(i - 1)) > 50)
                                  .count();
            double pnn50pct = pnn50 * 100.0 / (rr.size() - 1);

            result.setText(String.format(
                    "mean RR %.1f ms | SDNN %.1f ms | RMSSD %.1f ms | pNN50 %.1f %% | mean HR %.1f bpm",
                    mean, sdnn, rmssd, pnn50pct, 60000.0 / mean));

            XYChart.Series<Number, Number> series = new XYChart.Series<>();
            series.setName("HR (bpm)");
            for (int i = 0; i < rr.size(); i++)
                series.getData().add(new XYChart.Data<>(i, 60000.0 / rr.get(i)));
            chart.getData().setAll(series);

        } catch (Exception ex) {
            result.setText("파싱 오류: " + ex.getMessage());
        }
    }
}