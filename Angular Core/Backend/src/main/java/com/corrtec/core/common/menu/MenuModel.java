package com.corrtec.core.common.menu;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.corrtec.core.common.metaobjects.systable.SysTableModel;

@Table(name = "sysmenu", schema = "crsetupadmin")
@Entity
public class MenuModel {
	@Id
	@Column(name = "MENU_SEQ")
	Integer id;
	@Column(name = " MENU_TEXT")
	String text;
	@Column(name = " MENU_LEVEL")
	Integer level;
	@Column(name = " PRNT_SEQ")
	Integer prntsysseq;
	@Column(name = "ROUTR_PATH")
	String routerPath;
	@Column(name = "ACTION_URL")
	String actionUrl;
	@Column(name = "COMPNENT")
	String component;
	@Column(name = "MENU_POS")
	Integer position;
	@Column(name = "TBL_ID")
	Integer tblId;
	@Transient
	List<MenuModel> items;

	@Column (name="FLDR_COD")
	Integer fldrCod;
	
	@Column (name="FLDR_KEY")
	String fldrKey;
	
	@Column (name="STS_LIST")
	String stsList;
	
	@OneToOne(optional = true)
	@JoinColumn(name = "TBL_ID", referencedColumnName = "TBL_ID", insertable = false, updatable = false)
	private SysTableModel tableModel;

	public SysTableModel getTableModel() {
		return tableModel;
	}

	public void setTableModel(SysTableModel tableModel) {
		this.tableModel = tableModel;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public Integer getTblId() {
		return tblId;
	}

	public void setTblId(Integer tblId) {
		this.tblId = tblId;
	}

	public void setText(String text) {
		this.text = text;
	}

	public Integer getLevel() {
		return level;
	}

	public void setLevel(Integer level) {
		this.level = level;
	}

	public Integer getPrntsysseq() {
		return prntsysseq;
	}

	public void setPrntsysseq(Integer prntsysseq) {
		this.prntsysseq = prntsysseq;
	}

	public String getRouterPath() {
		return routerPath;
	}

	public void setRouterPath(String routerPath) {
		this.routerPath = routerPath;
	}

	public String getActionUrl() {
		return actionUrl;
	}

	public void setActionUrl(String actionUrl) {
		this.actionUrl = actionUrl;
	}

	public String getComponent() {
		return component;
	}

	public void setComponent(String component) {
		this.component = component;
	}

	public Integer getPosition() {
		return position;
	}

	public void setPosition(Integer position) {
		this.position = position;
	}

	public List<MenuModel> getItems() {
		return items;
	}

	public void setItems(List<MenuModel> items) {
		this.items = items;
	}

	public Integer getFldrCod() {
		return fldrCod;
	}

	public void setFldrCod(Integer fldrCod) {
		this.fldrCod = fldrCod;
	}

	public String getFldrKey() {
		return fldrKey;
	}

	public void setFldrKey(String fldrKey) {
		this.fldrKey = fldrKey;
	}

	public String getStsList() {
		return stsList;
	}

	public void setStsList(String stsList) {
		this.stsList = stsList;
	}

}
