package com.corrtec.mis.common;

import java.io.File;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.NumberFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.engine.type.JREnum;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimplePdfExporterConfiguration;
import net.sf.jasperreports.export.SimplePdfReportConfiguration;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

@Service
public class ReportExporter<T> {
	protected Path fileStorageLocation;

	public JasperReport compileReport(String formatPath) throws Throwable {
		JasperReport jasperReport = null;
		File file = ResourceUtils.getFile(formatPath);
		jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

		return jasperReport;
	}

	public JasperPrint PopulateReport(Map<String, Object> parameters, List<T> model, String formatPath)
			throws Throwable, Throwable {
		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(model);
		JasperPrint jasperPrint = JasperFillManager.fillReport(compileReport(formatPath), parameters, dataSource);
		return jasperPrint;
	}

	public void exportReport(Map<String, Object> parameters, List<T> model, String fileName, String reportOutput,
			String filePath, String formatPath) throws Throwable {

		this.fileStorageLocation = Paths.get(filePath).toAbsolutePath().normalize();
		try {
			Files.createDirectories(this.fileStorageLocation);
		} catch (Exception ex) {
			throw new Exception("Failed to create the directory.", ex);
		}
		if (reportOutput.equals("pdf")) {
			exportToPdf(parameters, model, filePath + "/" + fileName + ".pdf", formatPath);
		} else if (reportOutput.equals("xls")) {
			exportToXlsx(parameters, model, filePath + "/" + fileName + ".xls", formatPath);
		}
	}

	public void exportToPdf(Map<String, Object> parameters, List<T> model, String fileName, String formatPath)
			throws Throwable {
		JRPdfExporter exporter = new JRPdfExporter();

		exporter.setExporterInput(new SimpleExporterInput(PopulateReport(parameters, model, formatPath)));

		exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(fileName));

		SimplePdfReportConfiguration reportConfig = new SimplePdfReportConfiguration();
		reportConfig.setSizePageToContent(true);
		reportConfig.setForceLineBreakPolicy(false);

		SimplePdfExporterConfiguration exportConfig = new SimplePdfExporterConfiguration();
//		exportConfig.setMetadataAuthor(author);

		exporter.setConfiguration(reportConfig);
		exporter.setConfiguration(exportConfig);
		exporter.exportReport();

	}

	public void exportToXlsx(Map<String, Object> parameters, List<T> model, String fileName, String formatPath)
			throws Throwable {
		JRXlsxExporter exporter = new JRXlsxExporter();

		exporter.setExporterInput(new SimpleExporterInput(PopulateReport(parameters, model, formatPath)));
		exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(fileName));

		SimpleXlsxReportConfiguration reportConfig = new SimpleXlsxReportConfiguration();
//		reportConfig.setSheetNames(new String[] { sheetName });

		exporter.setConfiguration(reportConfig);
		exporter.exportReport();

	}
	
	public final String getFilename(String userName)
	{
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		final String fileName = userName + calendar.getTimeInMillis();
		return fileName;
	}

}
