/**
 * 
 */
package com.corrtec.corrrisk.common.fileupload;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
//import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.distribution.DistributionComputations;
import com.corrtec.corrrisk.partbought.PartBoughtComputations;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentComputations;
import com.corrtec.corrrisk.transaction.TransComputations;

/**
 * This is the service class for the File Upload component
 * 
 * @author Ammar Hussain
 *
 */

@Service
public class FileUploadService<T> {

	private final Path fileStorageLocation;
	private FileUploadRepository fileUploadRepository;
	private TransComputations transComputations;
	private PartBoughtComputations partBoughtComputations;
	private PartBoughtAmmendmentComputations partBoughtAmendmentComputations;
	private DistributionComputations distributionComputations;
	private TransLogService transLogger;
//	private EnmSysTable tableID = null;
//	private EnmSysTask taskID = null;

	/**
	 * @param fileUploadRepository
	 */
	@Autowired
	public FileUploadService(FileUploadRepository fileUploadRepository, TransComputations transComputations,
			PartBoughtComputations partBoughtComputations, DistributionComputations distributionComputations,
			PartBoughtAmmendmentComputations partBoughtAmendmentComputations,
			TransLogService transLogger) {
		this.fileStorageLocation = Paths.get("temp").toAbsolutePath().normalize();
		this.fileUploadRepository = fileUploadRepository;
		this.transComputations = transComputations;
		this.partBoughtComputations = partBoughtComputations;
		this.partBoughtAmendmentComputations = partBoughtAmendmentComputations;
		this.distributionComputations = distributionComputations;
		this.transLogger = transLogger;

		try {
			Files.createDirectories(this.fileStorageLocation);
		} catch (Exception ex) {
			throw new CorrCustomException("fileupload.couldNotCreateTheDirectoryWhereTheUploadedFilesWillBeStored",
					null);
		}
	}

	/**
	 * This method stores a new file into the FileUploadRepository with respect to
	 * the linkDealSysSeq
	 * 
	 * @param linkedDealSysSeq
	 * @param linkedDealType
	 * @param desc
	 * @param file
	 * @param versionNo
	 * @return
	 * @see com.corrtec.corrrisk.common.fileupload.FileUploadRepository
	 */
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public FileUploadModel storeFile(long linkedDealSysSeq, String linkedDealType, String desc, MultipartFile file,
			int versionNo) {
		// Normalize file name
		FileUploadModel fileUploadModel = new FileUploadModel();
		String fileName = StringUtils.cleanPath(file.getOriginalFilename());

		// Check if the file's name contains invalid characters
		if (fileName.contains("..")) {
			throw new CorrCustomException("fileupload.filenameContainsInvalidPathSequence" + fileName, null);
		}
		// Copy file to the target location (Replacing existing file with the same name)
//            Path targetLocation = this.fileStorageLocation.resolve(fileName);
		fileUploadModel.setFileName(file.getOriginalFilename());
		fileUploadModel.setFileType(file.getContentType());
		BigDecimal valKB = new BigDecimal(file.getSize() / 1024);
		fileUploadModel.setFileSize(valKB);
		fileUploadModel.setLinkedDealSysSeq(linkedDealSysSeq);
		fileUploadModel.setFileDescription(desc);
//		byte[] byteArr = file.getBytes();
		byte[] byteArr;
		try {
			byteArr = file.getBytes();
		} catch (Exception ex) {
			throw new CorrCustomException("fileupload.fileCannotBeConverted", null);
		}
		fileUploadModel.setFileRaw(byteArr);
		fileUploadModel.setLinkedDealType(linkedDealType);
		// TODO: UI will define deal type
//            fileUploadModel.setFileRaw(IOUtils.toByteArray(file.getInputStream()));

		// TODO: (Asad Sheikh) Invoke a generic method to increment the version number
		// of the parent transaction

		boolean bConcurrencyCheck = this.checkParent(linkedDealSysSeq, linkedDealType, versionNo);

		if (bConcurrencyCheck) {
			FileUploadModel savedfileUploadModel = fileUploadRepository.save(fileUploadModel);
			createTransLog(linkedDealSysSeq, linkedDealType, EnmSysStatus.Entered, EnmSysTask.ADD_ATTACHMENT);
			return savedfileUploadModel;
		} else {
			return null;
		}

	}

	/**
	 * This method gets the blob of a selected file from the FileUploadRepository
	 * with respect to the sysSeq and convert into its appropriate file format
	 * 
	 * @param SysSeq
	 * @return
	 * @see com.corrtec.corrrisk.common.fileupload.FileUploadRepository
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Resource loadFileAsResource(long SysSeq) {
		try {

			FileUploadModel fileUploadModel = fileUploadRepository.findBySysSeq(SysSeq);
			String FileName = fileUploadModel.getFileName();
			Path filePath = this.fileStorageLocation.resolve(FileName).normalize();

			byte[] bytes = fileUploadModel.getFileRaw();

			InputStream inputStream = new ByteArrayInputStream(bytes);

			try {
				Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
			} catch (IOException e) {
//				e.printStackTrace();
				throw new CorrCustomException("fileupload.cannotConvertIntoFile", null);

			}
			Resource resource = new UrlResource(filePath.toUri());
			if (resource.exists()) {
				return resource;
			} else {
				throw new CorrCustomException("fileupload.fileNotFound" + FileName, null);
			}
		} catch (MalformedURLException ex) {
			throw new CorrCustomException("fileupload.fileNotFound", null);
		}
	}

	/**
	 * This method gets a list of all files from the FileUploadRepository with
	 * respect to the linkDealSysSeq
	 * 
	 * @param linkedDealSysSeq
	 * @return
	 * @see com.corrtec.corrrisk.common.fileupload.FileUploadRepository
	 */
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<FileUploadModel> loadMultipleFilesAsResource(long linkedDealSysSeq) {

		List<FileUploadModel> fileUploadModel = fileUploadRepository.findAllByLinkedDealSysSeq(linkedDealSysSeq);

		return fileUploadModel;
	}

	/**
	 * This method deletes a selected file from the FileUploadRepository with
	 * respect to the sysSeq
	 * 
	 * @param Id
	 * @param linkedDealSysSeq
	 * @param linkedDealType
	 * @param versionNo
	 * @see com.corrtec.corrrisk.common.fileupload.FileUploadRepository
	 */
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void deleteFile(long Id, long linkedDealSysSeq, String linkedDealType, int versionNo) {

		boolean bConcurrencyCheck = this.checkParent(linkedDealSysSeq, linkedDealType, versionNo);

		if (bConcurrencyCheck) {
			fileUploadRepository.deleteById(Id);
			createTransLog(linkedDealSysSeq, linkedDealType, EnmSysStatus.Modified, EnmSysTask.DELETE_ATTACHMENT);
		}
	}

	/**
	 * This method updates the description of a selected file in the
	 * FileUploadRepository with respect to the sysSeq
	 * 
	 * @param id
	 * @param desc
	 * @param linkedDealSysSeq
	 * @param linkedDealType
	 * @param versionNo
	 * @return
	 * @see com.corrtec.corrrisk.common.fileupload.FileUploadRepository
	 */
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public FileUploadModel update(long id, String desc, long linkedDealSysSeq, String linkedDealType, int versionNo) {

		if (!fileUploadRepository.existsById(id))
			throw new CorrCustomException("generic.ResrNotFound", null);
		FileUploadModel fileUploadModel = fileUploadRepository.findBySysSeq(id);
		fileUploadModel.setFileDescription(desc);

		boolean bConcurrencyCheck = this.checkParent(linkedDealSysSeq, linkedDealType, versionNo);

		if (bConcurrencyCheck) {

			FileUploadModel model = fileUploadRepository.save(fileUploadModel);
			createTransLog(linkedDealSysSeq, linkedDealType, EnmSysStatus.Modified, EnmSysTask.MODIFY_ATTACHMENT);
			// TODO: (Asad Sheikh) Invoke a generic method to increment the version number
			// of the parent transaction
			return model;
		} else {
			return null;
		}
	}

	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private void createTransLog(long linkedDealSysSeq, String linkedDealType, EnmSysStatus statusID, EnmSysTask taskID) {

		Long parentRecordID = null;
		EnmSysTable tableID = null;
		int iDealType = -1;
		
		if (linkedDealType.equals("T")) {
			tableID = EnmSysTable.TRANSACTION;
			iDealType = ConstDealType.T;
		}
		if (linkedDealType.equals("PB")) {
			tableID = EnmSysTable.PARTICIPATION;
			iDealType = ConstDealType.PB;
		}
		if (linkedDealType.equals("D")) {
			tableID = EnmSysTable.DISTRIBUTION;
			iDealType = ConstDealType.D;
		}
		if (linkedDealType.equals("TA")) {
			tableID = EnmSysTable.TRANSACTION_AMEND;
			iDealType = ConstDealType.TA;
		}
		if (linkedDealType.equals("PBA")) {
			tableID = EnmSysTable.PARTICIPATION_AMEND;
			iDealType = ConstDealType.PBA;
		}
		if (linkedDealType.equals("DA")) {
			tableID = EnmSysTable.DISTRIBUTION_AMEND;
			iDealType = ConstDealType.DA;
		}
		//TODO: FOR AMENDMENT - ADD MORE DEAL TYPES LATER
		
		transLogger.add(linkedDealSysSeq, tableID, taskID, statusID, parentRecordID, iDealType);

	}

	@Transactional(propagation = Propagation.SUPPORTS, isolation = Isolation.READ_COMMITTED)
	private boolean checkParent(long linkedDealSysSeq, String linkedDealType, int versionNo) {
		boolean bResult;
		bResult = false;
		if (linkedDealType.equals("T")) {
			bResult = transComputations.PerformConcurrenyCheckAndUpdateVersion(linkedDealSysSeq, versionNo);
		}
		if (linkedDealType.equals("PB")) {
			bResult = partBoughtComputations.PerformConcurrenyCheckAndUpdateVersion(linkedDealSysSeq, versionNo);
		}
		if (linkedDealType.equals("D")) {
			bResult = distributionComputations.PerformConcurrenyCheckAndUpdateVersion(linkedDealSysSeq, versionNo);
		}
		if (linkedDealType.equals("TA")) {
//			bResult = transComputations.PerformConcurrenyCheckAndUpdateVersion(linkedDealSysSeq, versionNo);
			bResult = true;
		}
		if (linkedDealType.equals("PBA")) {
//			bResult = partBoughtAmendmentComputations.PerformConcurrenyCheckAndUpdateVersion(linkedDealSysSeq, versionNo);
			bResult = true;
		}
		if (linkedDealType.equals("DA")) {
//			bResult = distributionComputations.PerformConcurrenyCheckAndUpdateVersion(linkedDealSysSeq, versionNo);
			bResult = true;
		}
		return bResult;
	}

	public String linkedDealType(String dealType) {
		String linkedDealType = "";
		if (dealType.equals("T")) {
			linkedDealType = "Transaction";
		}
		if (dealType.equals("D")) {
			linkedDealType = "Distribution";
		}
		if (dealType.equals("PB")) {
			linkedDealType = "Participation Bought";
		}
		if (dealType.equals("TA")) {
			linkedDealType = "Transaction Amendment";
		}
		if (dealType.equals("DA")) {
			linkedDealType = "Distribution Amendment";
		}
		if (dealType.equals("PBA")) {
			linkedDealType = "Participation Bought Amendment";
		}
		return linkedDealType;
	}
}