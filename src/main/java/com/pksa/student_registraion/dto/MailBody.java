package com.pksa.student_registraion.dto;

public class MailBody {
	 private String to;
	    private String text;
	    private String subject;

	    public MailBody(String to, String text, String subject) {
	        this.to = to;
	        this.text = text;
	        this.subject = subject;
	    }

	    public String getTo() {
	        return to;
	    }

	    public void setTo(String to) {
	        this.to = to;
	    }

	    public String getText() {
	        return text;
	    }

	    public void setText(String text) {
	        this.text = text;
	    }

	    public String getSubject() {
	        return subject;
	    }

	    public void setSubject(String subject) {
	        this.subject = subject;
	    }

}
