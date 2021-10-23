package com.corrtec.core.security.user;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.hibernate.annotations.NaturalId;

import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.security.user.Role;
import com.corrtec.core.security.site.SiteModel;
 
@Entity
@Table(schema="crsetupadmin", name = "users", uniqueConstraints = {
        @UniqueConstraint(columnNames = {
            "username"
        })
})
public class User{
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="ID")
	private Long sysSeq;
 
    @NotNull
    @Size( max = 50)
    private String name;
 
    @NotNull
    @Size( max = 50)
    private String username;
 
    @NaturalId
    @NotBlank
    @Size(max = 50)
    @Email
    private String email;
 
    @NotNull
    @Size( max = 100)
    private String password;
    
    @Column(name="SITE_SYS_SEQ")
    private Long siteSysSeq;
 
    @ManyToOne(optional = true)
	@JoinColumn(name = "SITE_SYS_SEQ", referencedColumnName = "SITE_SYS_SEQ", insertable = false, updatable = false)
	private SiteModel siteModel;
    
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(schema="crsetupadmin", name = "user_roles", 
    	joinColumns = @JoinColumn(name = "user_id"), 
    	inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>();
 
    public User() {}
 
    public User(String name, String username, String email,SiteModel siteModel, String password) {
        this.name = name;
        this.username = username;
        this.email = email;
        this.siteModel = siteModel;
        this.password = password;
    }
// 
//    public User(Long sysSeq, @NotNull @Size(max = 50) String name, @NotNull @Size(max = 50) String username,
//			@NotBlank @Size(max = 50) @Email String email, @NotNull @Size(max = 100) String password, Long siteSysSeq,
//			SiteModel siteModel, Set<Role> roles) {
//		super();
//		this.sysSeq = sysSeq;
//		this.name = name;
//		this.username = username;
//		this.email = email;
//		this.password = password;
//		this.siteSysSeq = siteSysSeq;
//		this.siteModel = siteModel;
//		this.roles = roles;
//	}

	public SiteModel getSiteModel() {
		return siteModel;
	}

	public void setSiteModel(SiteModel siteModel) {
		this.siteModel = siteModel;
	}

	public Long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(Long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getUsername() {
        return username;
    }
 
    public void setUsername(String username) {
        this.username = username;
    }
 
    public String getName() {
        return name;
    }
 
    public void setName(String name) {
        this.name = name;
    }
 
    public String getEmail() {
        return email;
    }
 
    public void setEmail(String email) {
        this.email = email;
    }
 
    public String getPassword() {
        return password;
    }
 
    public void setPassword(String password) {
        this.password = password;
    }
 
    public Set<Role> getRoles() {
        return roles;
    }
 
    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}