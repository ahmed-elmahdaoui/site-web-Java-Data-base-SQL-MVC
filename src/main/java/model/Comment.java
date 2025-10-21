package model;

import java.sql.Date;

public class Comment {
	
	private int idPost;
	private  String content,nom;
	private Date dateComment;
	public Comment(int idPost, String content, String nom, Date dateComment) {
		super();
		this.idPost = idPost;
		this.content = content;
		this.nom = nom;
		this.dateComment = dateComment;
	}
	public int getIdPost() {
		return idPost;
	}
	public void setIdPost(int idPost) {
		this.idPost = idPost;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public Date getDateComment() {
		return dateComment;
	}
	public void setDateComment(Date dateComment) {
		this.dateComment = dateComment;
	}
	
	

}
