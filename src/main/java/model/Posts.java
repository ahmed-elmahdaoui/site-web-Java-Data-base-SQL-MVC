package model;

import java.sql.Date;

public class Posts {

	private int id ;
	private String titreAppreciation,content,auteur;
	private Date datePublication,dateModification;
	
	public Posts( int id,String titreAppreciation, String content, String auteur) {
		super();
		this.titreAppreciation = titreAppreciation;
		this.content = content;
		this.auteur = auteur;
		this.id=id;
	}
	public Posts( String titreAppreciation, String content, String auteur) {
		super();
		this.titreAppreciation = titreAppreciation;
		this.content = content;
		this.auteur = auteur;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitreAppreciation() {
		return titreAppreciation;
	}
	public void setTitreAppreciation(String titreAppreciation) {
		this.titreAppreciation = titreAppreciation;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getAuteur() {
		return auteur;
	}
	public void setAuteur(String auteur) {
		this.auteur = auteur;
	}
	public Date getDatePublication() {
		return datePublication;
	}
	public void setDatePublication(Date datePublication) {
		this.datePublication = datePublication;
	}
	public Date getDateModification() {
		return dateModification;
	}
	public void setDateModification(Date dateModification) {
		this.dateModification = dateModification;
	}
	
	
}
