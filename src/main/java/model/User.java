package model;

import java.sql.Date;

public class User {

	private  String nom,pwd;
	private Date date ;
	
	
	
	public User(String nom, String pwd, Date date) {
		super();
		this.nom = nom;
		this.pwd = pwd;
		this.date = date;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	
}
