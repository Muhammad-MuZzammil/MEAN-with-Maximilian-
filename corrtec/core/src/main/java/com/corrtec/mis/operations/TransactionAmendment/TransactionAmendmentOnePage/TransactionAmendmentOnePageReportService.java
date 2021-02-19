package com.corrtec.mis.operations.TransactionAmendment.TransactionAmendmentOnePage;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.springframework.web.multipart.MultipartFile;

import com.corrtec.core.configuration.params.sysParams.SysParamsRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.currency.CurrencyRepository;
import com.corrtec.corrrisk.common.comment.CommentGridDto;
import com.corrtec.corrrisk.common.comment.CommentRepository;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.distribution.DistributionGridDto;
import com.corrtec.corrrisk.distribution.DistributionMapper;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.transaction.TransCollateralDetailDto;
import com.corrtec.corrrisk.transaction.TransCollateralMapper;
import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransCollateralService;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.TransactionService;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentCollateralDetailDto;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentCollateralMapper;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentCollateralModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentCollateralService;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentModel;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentRepository;
import com.corrtec.mis.common.ReportExporter;
import com.corrtec.mis.common.ReportEntry.ReportEntryModel;
import com.corrtec.mis.operations.Transaction.TransactionReportMapper;
import com.corrtec.mis.operations.Transaction.TransactionOnePage.TransactionOnePageDBClass;
import com.corrtec.mis.operations.TransactionAmendment.TransactionAmendmentReportMapper;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperReport;

@Service
public class TransactionAmendmentOnePageReportService extends ReportExporter<TransactionAmendmentOnePageDBClass> {
	@Autowired
	TransactionService transService;
	@Autowired
	TransactionAmendmentReportMapper transAmendmentMapper;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	TransactionRepository transactionRepository;
	@Autowired
	TransactionAmendmentRepository transactionAmendmentRepository;
	@Autowired
	TransactionAmendmentCollateralService transAmendmentCollateralService;
	@Autowired
	TransactionAmendmentCollateralMapper transAmendmentCollateralMapper;
	@Autowired
	CurrencyRepository currencyRepository;
	@Autowired
	SysParamsRepository sysParamsRepository;
	@Autowired
	DistributionRepository distributionRepository;
	@Autowired
	CommentRepository commentRepository;
	@Autowired
	DistributionMapper distributionMapper;

	String fileStoreFolderPath = "temp";

	public boolean generateReport(Long id, String fileName, Map<String, Object> parameters) {

		boolean bResult = true;
		List<TransactionAmendmentOnePageDBClass> modelObject = reportData(id);
		exportReport(modelObject, fileName, parameters);
		return bResult;
	}

	public boolean exportReport(List<TransactionAmendmentOnePageDBClass> modelObject, String fileName,
			Map<String, Object> parameters) {

		boolean bResult = true;
		JasperReport jasperReporteExposure = null;
		File fileExposure = null;
		try {
			fileExposure = ResourceUtils.getFile(
					"src/main/java/com/corrtec/mis/operations/Transaction/TransactionOnePage/TransExposureReport.jrxml");
			jasperReporteExposure = JasperCompileManager.compileReport(fileExposure.getAbsolutePath());
		} catch (FileNotFoundException | JRException e1) {
			e1.printStackTrace();
		}
		JasperReport jasperReporteCltr = null;
		File fileCltr = null;
		try {
			fileCltr = ResourceUtils.getFile(
					"src/main/java/com/corrtec/mis/operations/Transaction/TransactionOnePage/TransCollateral.jrxml");
			jasperReporteCltr = JasperCompileManager.compileReport(fileCltr.getAbsolutePath());
		} catch (FileNotFoundException | JRException e1) {
			e1.printStackTrace();
		}
		JasperReport jasperReporteComments = null;
		File fileComments = null;
		try {
			fileComments = ResourceUtils.getFile(
					"src/main/java/com/corrtec/mis/operations/Transaction/TransactionOnePage/TransComments.jrxml");
			jasperReporteComments = JasperCompileManager.compileReport(fileComments.getAbsolutePath());
		} catch (FileNotFoundException | JRException e1) {
			e1.printStackTrace();
		}
		JasperReport jasperReporteDistribution = null;
		File fileDistribution = null;
		try {
			fileDistribution = ResourceUtils.getFile(
					"src/main/java/com/corrtec/mis/operations/Transaction/TransactionOnePage/TransDistribution.jrxml");
			jasperReporteDistribution = JasperCompileManager.compileReport(fileDistribution.getAbsolutePath());
		} catch (FileNotFoundException | JRException e1) {
			e1.printStackTrace();
		}
		parameters.put("ReportTitle", "Transaction Amendment Report");
		parameters.put("subreportParameter", jasperReporteExposure);
		parameters.put("subreportParameterCltr", jasperReporteCltr);
		parameters.put("subreportParameterComments", jasperReporteComments);
		parameters.put("subreportParameterDistribution", jasperReporteDistribution);

		try {
			exportReport(parameters, modelObject, fileName, "pdf", fileStoreFolderPath,
					"src/main/java/com/corrtec/mis/operations/TransactionAmendment/TransactionAmendmentOnePage/TransactionAmendmentOnePageRportPdf.jrxml");
		} catch (Throwable e) {
			e.printStackTrace();
		}

		return bResult;
	}

	public List<TransactionAmendmentOnePageDBClass> reportData(Long id) {
		String sysCcyName = sysCcyCode();
		List<TransactionAmendmentModel> trxModel = transactionAmendmentRepository.findAllBySysSeq(id);
		List<TransactionAmendmentOnePageDBClass> modelObject = transAmendmentMapper
				.TransactionAmendmentModelToTransactionAmendmentOnePageDBClass(trxModel);
		modelObject.get(0).setSysCcyName(sysCcyName);
		List<DAALimitExposureDto> dtoExposure = transService.fetchDealExposureConslidated(id);
		for (int i = 0; i < dtoExposure.size(); i++) {
			dtoExposure.get(i).setCcyName(modelObject.get(0).getCcyName());
			dtoExposure.get(i).setSysCcyName(sysCcyName);
			dtoExposure.get(i).setCountervalue("Countervalue");
		}
//		List<DAALimitExposureDto> sortedDtoExposure = dtoExposure.stream()
//				.sorted(Comparator.comparing(DAALimitExposureDto::getLimitTypeName)).collect(Collectors.toList());
		modelObject.get(0).setDtoDAAExposuresAll(dtoExposure);
		if (modelObject.get(0).getIsBidDeal() == 1) {
			modelObject.get(0).setBidCredit("Bid");
		} else {
			modelObject.get(0).setBidCredit("Credit");
		}
		if (modelObject.get(0).getIsRefrReq() == 1) {
			modelObject.get(0).setRefrReq("Yes");
		} else {
			modelObject.get(0).setRefrReq("No");
		}
		modelObject.get(0)
				.setDealTenor(TimeUnit.DAYS.convert(
						Math.abs(modelObject.get(0).getMatDate().getTime() - modelObject.get(0).getStDate().getTime()),
						TimeUnit.MILLISECONDS));
		if (trxModel.get(0).getBidTrxSysSeq() != null) {
			modelObject.get(0).setBidTrxRefNo(transactionRepository
					.findById(modelObject.get(0).getBidTrxSysSeq()).get().getContrRefNo());
		}
		List<TransactionAmendmentCollateralModel> transAmendmentCollateralModel = transAmendmentCollateralService
				.getGrid(id);
		List<TransactionAmendmentCollateralDetailDto> transAmendmentCollateralList = transAmendmentCollateralMapper
				.TransAmendCltrlModelsToTransAmendCltrlDetailDtos(transAmendmentCollateralModel);
		modelObject.get(0).setTransCollateralList(transAmendmentCollateralList);
		for (int i = 0; i < transAmendmentCollateralList.size(); i++) {
			transAmendmentCollateralList.get(i).setCcyName(transAmendmentCollateralList.get(0).getCcyName());
			transAmendmentCollateralList.get(i).setSysCcyName(sysCcyName);
		}
		List<CommentGridDto> commentGridDto = commentRepository.fetchCommentGridByPrntId(id);
		modelObject.get(0).setCommentGridDto(commentGridDto);
		List<DistributionModel> distributionModel = distributionRepository.findByTrxSysSeq(id);
		List<DistributionGridDto> distributionGridDto = distributionMapper
				.DistributionModelToDistributionGridDto(distributionModel);
		for (int i = 0; i < distributionGridDto.size(); i++) {
			distributionGridDto.get(i).setCcyName(distributionGridDto.get(0).getCcyName());
			distributionGridDto.get(i).setSysCcyName(sysCcyName);
		}
		modelObject.get(0).setDistributionGridDto(distributionGridDto);
		getComments(id, modelObject);
		return modelObject;
	}

	public List<TransactionAmendmentOnePageDBClass> getComments(Long id,
			List<TransactionAmendmentOnePageDBClass> modelObject) {
		String sqlBookingBranchComments = null, sqlFirstAppr = null, sqlSecndAppr = null;
		List<TransactionAmendmentOnePageDBClass> modelBookingBranchComments = null;
		List<TransactionAmendmentOnePageDBClass> modelFirstAppr = null;
		List<TransactionAmendmentOnePageDBClass> modelSecndAppr = null;
		sqlBookingBranchComments = "SELECT C.COMMENT_TEXT bookingBranchComments FROM CORRRISKADMIN.TRX_COMMENT C WHERE TRX_COMMENT_SYS_SEQ = "
				+ "(SELECT MIN(TRX_COMMENT_SYS_SEQ) FROM CORRRISKADMIN.TRX_COMMENT WHERE TRX_PRNT_SYS_SEQ = " + id
				+ " AND TRX_CHILD_SYS_SEQ IS NULL AND TRX_PRNT_DL_TYPE = 'TA' AND TRX_PRNT_STATUS = 10)";
		sqlFirstAppr = "SELECT C.COMMENT_TEXT firstApprComments, c.DT_TIME firstApprDate, U.USERNAME firstApprUsername  "
				+ "FROM CORRRISKADMIN.TRX_COMMENT C JOIN CRSETUPADMIN.USERS U ON c.USER_SYS_SEQ = U.USR_SYS_SEQ "
				+ "WHERE TRX_COMMENT_SYS_SEQ = (SELECT MAX(TRX_COMMENT_SYS_SEQ) FROM CORRRISKADMIN.TRX_COMMENT WHERE TRX_PRNT_SYS_SEQ = "
				+ id + " AND TRX_CHILD_SYS_SEQ IS NULL AND TRX_PRNT_DL_TYPE = 'TA' AND TRX_PRNT_STATUS = 640)";
		sqlSecndAppr = "SELECT C.COMMENT_TEXT secndApprComments, c.DT_TIME secndApprDate, U.USERNAME secndApprUsername "
				+ "FROM CORRRISKADMIN.TRX_COMMENT C JOIN CRSETUPADMIN.USERS U ON c.USER_SYS_SEQ = U.USR_SYS_SEQ WHERE  TRX_PRNT_SYS_SEQ = "
				+ id + " AND TRX_CHILD_SYS_SEQ IS NULL AND TRX_PRNT_DL_TYPE = 'TA' AND TRX_PRNT_STATUS = 560";
		modelBookingBranchComments = jdbcTemplate.query(sqlBookingBranchComments,
				new BeanPropertyRowMapper(TransactionAmendmentOnePageDBClass.class));
		modelFirstAppr = jdbcTemplate.query(sqlFirstAppr,
				new BeanPropertyRowMapper(TransactionAmendmentOnePageDBClass.class));
		modelSecndAppr = jdbcTemplate.query(sqlSecndAppr,
				new BeanPropertyRowMapper(TransactionAmendmentOnePageDBClass.class));
		if (!modelBookingBranchComments.isEmpty()) {
			modelObject.get(0).setBookingBranchComments(modelBookingBranchComments.get(0).getBookingBranchComments());
		}
		if (!modelFirstAppr.isEmpty()) {
			modelObject.get(0).setFirstApprComments(modelFirstAppr.get(0).getFirstApprComments());
			modelObject.get(0).setFirstApprDate(modelFirstAppr.get(0).getFirstApprDate());
			modelObject.get(0).setFirstApprUsername(modelFirstAppr.get(0).getFirstApprUsername());
		}
		if (!modelSecndAppr.isEmpty()) {
			modelObject.get(0).setSecndApprComments(modelSecndAppr.get(0).getSecndApprComments());
			modelObject.get(0).setSecndApprDate(modelSecndAppr.get(0).getSecndApprDate());
			modelObject.get(0).setSecndApprUsername(modelSecndAppr.get(0).getSecndApprUsername());
		}
		return modelObject;
	}

	public String sysCcyCode() {
		return currencyRepository.findBySysSeq(sysParamsRepository.findById(1L).get().getSbc()).getCcyCode();
	}

	public Resource loadFileAsResource(String fileName) {
		try {
			final Path fileStorageLocation = Paths.get(fileStoreFolderPath).toAbsolutePath().normalize();

			fileName = fileName + ".pdf";
			Path filePath = fileStorageLocation.resolve(fileName).normalize();

			File file = new File(fileStoreFolderPath + "/" + fileName);
			MultipartFile multipartFile;
			byte[] bytes = null;
			ReportEntryModel reportEntryModel = new ReportEntryModel();
			String contentType = "application/pdf";
			try {
				FileInputStream input = new FileInputStream(file);
				multipartFile = new MockMultipartFile(fileName, file.getName(), contentType, input);
				bytes = multipartFile.getBytes();
			} catch (Exception e) {
			}
			InputStream inputStream = new ByteArrayInputStream(bytes);
			try {
				Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
			} catch (IOException e) {
				throw new CorrCustomException("fileupload.cannotConvertIntoFile", null);
			}
			Resource resource = new UrlResource(filePath.toUri());
			if (resource.exists()) {
				return resource;
			} else {
				throw new CorrCustomException("fileupload.fileNotFound" + fileName, null);
			}
		} catch (MalformedURLException ex) {
			throw new CorrCustomException("fileupload.fileNotFound", null);
		}
	}
}
