package com.lamfc.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lamfc.service.LAMFService;

@RestController
@CrossOrigin("*")
public class LAMFController {

	@Autowired
	private LAMFService lamfService;

	@PostMapping("/calculate")
	public Map<String, Double> calculate(
			@RequestBody Map<String, String> request) {

		double corpus =
				Double.parseDouble(request.get("corpus"));

		double roiMF =
				Double.parseDouble(request.get("roiMF"));

		double loanAmount =
				Double.parseDouble(request.get("loanAmount"));

		double roiLAMF =
				Double.parseDouble(request.get("roiLAMF"));

		int tenure =
				Integer.parseInt(request.get("tenure"));

		return lamfService.calculateLAMF(
				corpus,
				roiMF,
				loanAmount,
				roiLAMF,
				tenure
				);
	}

}
