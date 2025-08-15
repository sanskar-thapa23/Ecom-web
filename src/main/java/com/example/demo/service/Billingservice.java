package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Billing;

public interface Billingservice {
	 void addbill(Billing bill);
	 void deletebill(int id);
	 List<Billing>bill();
	

}
