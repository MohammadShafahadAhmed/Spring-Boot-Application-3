package com.vcube.sbapp04.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Desktop implements Computer{

	@Override
	public void show() {
		System.out.println("Show method called from Desktop..!!!");
	}

}
