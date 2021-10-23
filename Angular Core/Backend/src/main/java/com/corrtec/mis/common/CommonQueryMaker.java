package com.corrtec.mis.common;

import java.util.Date;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

import com.corrtec.core.base.BaseObject;
import com.corrtec.mis.common.ReportEntry.ReportEntryModel;
import com.corrtec.mis.common.ReportEntry.ReportEntryRepository;
import com.corrtec.mis.security.UserDetail.UserDBClass;

//@Component
public abstract class CommonQueryMaker<T> extends BaseObject {

//	public CommonQueryMaker() {
//
//	}
	@Autowired
	ReportEntryRepository reportEntryRepository;

	public boolean generateReport(T modelObject) {

		boolean bResult = true;
		StringBuilder queryString = new StringBuilder("");
		queryString.append(selectClause() + " " + JoinClause(modelObject) + " " + whereClause(modelObject));
		String sql = queryString.toString();
		if (sql.substring(sql.length() - 4, sql.length()).equals(" AND")) {
			sql = sql.substring(0, sql.length() - 4);
		}
		if (sql.substring(sql.length() - 5, sql.length()).equals("WHERE")) {
			sql = sql.substring(0, sql.length() - 5);
		}

		System.out.println("TRXALLDETAIL SQL" + sql);
		bResult = exportReport(modelObject, sql);
		if (bResult == true) {
			bResult = databaseEntry(modelObject);
		}
		return bResult;
	}

	public abstract String selectClause();

	public abstract String JoinClause(T modelObject);

	public abstract String whereClause(T modelObject);

	public abstract boolean exportReport(T modelObject, String sql);

	public abstract boolean databaseEntry(T modelObject);

	public abstract boolean emptyReportHandler(T modelObject);

}
