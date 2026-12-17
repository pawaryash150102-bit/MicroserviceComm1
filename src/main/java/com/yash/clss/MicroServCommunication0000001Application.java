package com.yash.clss;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.*
;@SpringBootApplication
public class MicroServCommunication0000001Application implements CommandLineRunner{
	private final static Logger logger=LoggerFactory.getLogger(MicroServCommunication0000001Application.class);
	
	
	@Autowired
	BooksRepo b;

	public static void main(String[] args) {
		SpringApplication.run(MicroServCommunication0000001Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		List<String> l=new ArrayList();
		sendDATA(l);
//		logger.info(l.toString());
		 for(int i=0;i<l.size();i++)
		 {
			 logger.info(l.toString());
		 }
		
	}
	public void sendDATA(List<String> l)
	{
		
		for(Books b1:b.findAll())
		{
			l.add(b1.toString());
		}
	}

}
