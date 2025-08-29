module JavaFX2 {
	requires javafx.controls;
	requires javafx.fxml;
	requires com.zaxxer.hikari;
	requires java.sql;
	requires org.slf4j;
	requires org.mybatis;
	requires org.kie.api;
	
	
	opens com.tetra.application to javafx.graphics,javafx.fxml;
	opens com.tetra.uicontrols to  javafx.graphics,javafx.fxml;
	opens com.tetra.uicontrols.controllers to avafx.graphics, javafx.fxml;
	
	opens com.tetra.common.model to org.mybatis;
	
}
