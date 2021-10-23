package com.corrtec.core.configuration.workflow.messaging.template.emailrecipient;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.configuration.workflow.messaging.template.todorecipient.TodoRecipientModel;

public class EmailRecipientController extends BaseController<EmailRecipientModel> {

	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
