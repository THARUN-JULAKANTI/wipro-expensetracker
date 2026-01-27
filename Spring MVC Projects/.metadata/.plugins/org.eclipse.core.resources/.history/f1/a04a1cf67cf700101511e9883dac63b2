package com.training.ui;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.training.model.Product;

@Controller
public class ProductController {
	@RequestMapping("/newProduct")
	public ModelAndView f1() {
		Product product=new Product();
		ModelAndView mav=new ModelAndView("ProductInput");
		mav.addObject("prod",product);
		return mav;
		
	}
}
