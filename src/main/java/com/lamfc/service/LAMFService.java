package com.lamfc.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class LAMFService {

	public Map<String, Double> calculateLAMF(double corpus,
			double roiMF,
			double loanAmount,
			double roiLAMF,
			int tenure) {

		double futureCorpus =
				corpus * Math.pow((1 + roiMF / 100), tenure);

		double simpleInterest =
				(loanAmount * roiLAMF * tenure) / 100;

		double totalRepayment =
				loanAmount + simpleInterest;

		double netProfit =
				futureCorpus - totalRepayment;

		Map<String, Double> result = new HashMap<>();

		result.put("futureCorpus", futureCorpus);
		result.put("loanInterest", simpleInterest);
		result.put("totalRepayment", totalRepayment);
		result.put("netProfit", netProfit);

		return result;
	}
}


