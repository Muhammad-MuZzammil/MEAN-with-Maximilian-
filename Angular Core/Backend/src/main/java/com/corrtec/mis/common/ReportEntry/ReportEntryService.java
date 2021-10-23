package com.corrtec.mis.common.ReportEntry;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.fileupload.FileUploadModel;

@Service
public class ReportEntryService {

	@Autowired
	ReportEntryRepository reportEntryRepository;
	@Autowired
	ReportEntryMapper reportEntryMapper;

	public List<ReportEntryGridDto> getAllReports(Long userSysSeq) {
		List<ReportEntryModel> model = reportEntryRepository.findAllByUserSysSeq(userSysSeq);
		List<ReportEntryGridDto> gridDto = reportEntryMapper.ConvertReportEntryModelToReportEntryGridDtos(model);
		return gridDto;
	}

	public List<ReportEntryGridDto> getAllReportsByReportType(Long userSysSeq, Long rptSysSeq) {
		List<ReportEntryModel> model = reportEntryRepository.findAllByUserSysSeqAndRptSysSeq(userSysSeq, rptSysSeq);
		List<ReportEntryGridDto> gridDto = reportEntryMapper.ConvertReportEntryModelToReportEntryGridDtos(model);
		return gridDto;
	}

	public Resource loadFileAsResource(long SysSeq) {
		try {
			final Path fileStorageLocation = Paths.get("src/main/resources/files").toAbsolutePath().normalize();
			if(!reportEntryRepository.existsBySysSeq(SysSeq))
			{
				throw new CorrCustomException("fileupload.fileNotFound", null);
			}
			ReportEntryModel model = reportEntryRepository.findBySysSeq(SysSeq);
			if (!model.getFileType().equals("pdf"))
				model.setFileType("xlsx");
			String FileName = model.getFileName() + "." + model.getFileType();
			Path filePath = fileStorageLocation.resolve(FileName).normalize();

			byte[] bytes = model.getFileRaw();

			InputStream inputStream = new ByteArrayInputStream(bytes);

			try {
				// COPY_ATTRIBUTES
				Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
			} catch (IOException e) {
//				e.printStackTrace();
				throw new CorrCustomException("fileupload.cannotConvertIntoFile", null);

			}
			Resource resource = new UrlResource(filePath.toUri());
			if (resource.exists()) {
				return resource;
			} else {
				// To be discussed
				throw new CorrCustomException("fileupload.fileNotFound" + FileName, null);
			}
		} catch (MalformedURLException ex) {
			throw new CorrCustomException("fileupload.fileNotFound", null);
		}
	}

	public void deleteFile(long Id) {

		reportEntryRepository.deleteById(Id);

	}

	public ReportEntryModel findFile(long Id) {

		return reportEntryRepository.findBySysSeq(Id);

	}
}
