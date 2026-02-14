package com.nt.service;

import com.nt.entity.Politican;

public interface IPoliticianMgmtService {
	public String registerPolitician(Politican politican);
	public Politican showPoliticianById(int id);
	public Iterable<Politican> showAllPolitican();
	

}
