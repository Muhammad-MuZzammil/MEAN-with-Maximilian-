/**
 * 
 */
package com.corrtec.corrrisk.common.fileupload;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * This is the repository class for the File Upload component.
 * 
 * @author Ammar Hussain
 *
 */

@Repository
public interface FileUploadRepository extends PagingAndSortingRepository<FileUploadModel, Long> {

	FileUploadModel findByFileName(String FileName);

	FileUploadModel findBySysSeq(long SysSeq);

	List<FileUploadModel> findAll();

	List<FileUploadModel> findAllByLinkedDealSysSeq(long linkedDealSysSeq);

	// Method to delete all files attachments / documents by parent deal sysSeq
	Long deleteByLinkedDealSysSeq(long linkedDealSysSeq);
	
	FileUploadModel deleteById(long Id);
}
