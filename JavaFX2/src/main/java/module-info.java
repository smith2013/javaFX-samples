module JavaFX2 {
	requires javafx.controls;
	requires javafx.fxml;
	requires com.zaxxer.hikari;
	requires java.sql;
	requires org.slf4j;
	requires org.mybatis;
	requires org.kie.api;
	requires org.drools.templates;
	requires hapi.base;
	requires com.fasterxml.jackson.databind;
	requires hapi.structures.v25;
	requires org.apache.poi.poi;
	requires org.apache.poi.ooxml;
	requires org.drools.ruleunits.api;
	requires ch.qos.logback.core;
	requires lombok;
	
	
	
	opens com.tetra.application to javafx.graphics,javafx.fxml;
	opens com.tetra.uicontrols to  javafx.graphics,javafx.fxml;
	opens com.tetra.uicontrols.controllers to javafx.graphics, javafx.fxml;
	
	opens com.tetra.common.model to org.mybatis;
	opens com.tetra.drools.model ;
	
	
	
}
