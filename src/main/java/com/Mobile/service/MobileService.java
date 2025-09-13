package com.Mobile.service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GlobalExceptionHandler.NameNotFoundException;
import com.GlobalExceptionHandler.PriceNotFountException;
import com.Mobile.dao.MobileDao;
import com.Mobile.entity.MobileEntity;

@Service
public class MobileService {
	@Autowired
	MobileDao md;
	public String postAll(List<MobileEntity> a) 
	{
		return md.postAll(a);
	}
//getting all value	
public List<MobileEntity> getAllElement() {
	return md.getAllElement();
}

public Optional<MobileEntity> getById(Integer a) {
	return md.getById(a);
}
public MobileEntity getbyid(Integer a) {
	return md.getbyid(a);
}

public String putvalue(MobileEntity m, Integer id) {
	return md.putvalue(m,id);
}

public String changeField( Integer price, Integer id) {
	return md.changeField(price,id);
}

public String changefiledreq( MobileEntity m, Integer id) {
	return md.changefiledreq(m,id);
}

public String deletebyid(Integer id) {
	return md.deletebyid(id);
}

public String deleteall() {
	return md.deleteall();
}
public MobileEntity getmax() {
	List<MobileEntity> x=md.getAllElement();	//getAllElement is already finded by me
	return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
}
public List<MobileEntity> sortelement() {
	List<MobileEntity> y=md.getAllElement();
	return y.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
}
public long getcount() {
	List<MobileEntity> z=md.getAllElement();
	return z.stream().map(x-> x.getColor()).distinct().count();
}

public Integer getmaxbyq() {
	return md.getmaxbyq();
}

public MobileEntity getmaxbyqi(Integer a) {
	return md.getmaxbyqi(a);
}

public List<MobileEntity> getmaxbyqin(Integer a, Integer b) {
	return md.getmaxbyqin(a,b);
}
public MobileEntity getpricejp(Integer a) {
	return md.getpricejp(a);
}

public String getbrandjp( Integer a) {
	return md.getbrandjp(a);
}

public List<MobileEntity> getjpbt(Integer a, Integer b) {
	return md.getmaxbyqin(a,b);
}

public Integer getjpsum() {
	return md.getjpsum();
}

public List<MobileEntity> getexcep(String a) throws NameNotFoundException {
	List<MobileEntity> x=md.getexcep(a);
	if(x.isEmpty()) {
		throw new NameNotFoundException("NOT FOUND");
	}
	else {
		return md.getexcep(a);
	}
}

public List<MobileEntity> getexcepprice(Integer a) throws PriceNotFountException {
	List<MobileEntity> x=md.getexcepprice(a);
	if(x.isEmpty()) {
		throw new PriceNotFountException("NOT FOUND");
	}
	else {
		return md.getexcepprice(a);
	}
}

}