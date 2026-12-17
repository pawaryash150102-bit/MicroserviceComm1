package com.yash.clss;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="books")
public class Books {
	@Id
	private int bid;
	private String bname;
	private String bauth;
	private String bpub;
	public Books(int bid, String bname, String bauth, String bpub) {
		super();
		this.bid = bid;
		this.bname = bname;
		this.bauth = bauth;
		this.bpub = bpub;
	}
	public Books() {
		super();
	}
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public String getBauth() {
		return bauth;
	}
	public void setBauth(String bauth) {
		this.bauth = bauth;
	}
	public String getBpub() {
		return bpub;
	}
	public void setBpubs(String bpub) {
		this.bpub = bpub;
	}
	@Override
	public String toString() {
		return "Books [bid=" + bid + ":, bname=" + bname + ":, bauth=" + bauth + ":, bpub=" + bpub + ":]";
//		return 
	}
	
	
}
