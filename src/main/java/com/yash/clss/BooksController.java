package com.yash.clss;

import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class BooksController {
	private BooksRepo br;
	private RetvalRepo rr;
	public BooksController(BooksRepo br,RetvalRepo rr)
	{
		this.br=br;
		this.rr=rr;
	}

	@GetMapping("/sendval")
	public retvals getMethodName() {
		int id=2222;
		int ida=1;
		retvals r=new retvals();
		Books b=br.findById(id).get();
		retvals rv=rr.findById(ida).get();
		String aa=b.toString();
		rv.setValsent(aa);
		rv.setSname("ServiceOne");
		rr.save(rv);
		r=rv;
		return r;
		
	}
	
}
