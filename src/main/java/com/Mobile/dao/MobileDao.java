package com.Mobile.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.Mobile.Repository.MobileRepository;
import com.Mobile.entity.MobileEntity;

@Repository
public class MobileDao {
		@Autowired
		MobileRepository mr;
		public String postAll(List<MobileEntity> a)
		{
			mr.saveAll(a);
			return "Saved Successfully";
		}

public List<MobileEntity> getAllElement() {
	return mr.findAll();
}

public Optional<MobileEntity> getById(Integer a) {
	return mr.findById(a);
}
public MobileEntity getbyid(Integer a) {
	return mr.findById(a).orElse(null);
}

public String putvalue(MobileEntity m, Integer id) {
	MobileEntity x=mr.findById(id).get();
	x.setBrand(m.getBrand());
	x.setPrice(m.getPrice());
	x.setSize(m.getSize());
	x.setColor(m.getColor());
	mr.save(x);
	return "Updated successfully";
}

public String changeField( Integer price, Integer id) {
	MobileEntity y=mr.findById(id).get();
	y.setPrice(price);
	mr.save(y);
	return "Successfully changed";
}

public String changefiledreq(MobileEntity m,  Integer id) {
	MobileEntity y=mr.findById(id).get();
	y.setPrice(m.getPrice());
	mr.save(y);
	return "Successfully changed";
}

public String deletebyid(Integer id) {
	mr.deleteById(id);

	return "Successfully deleted";
}

public String deleteall() {
	mr.deleteAll();
	return "Deleting all success";	
}

public Integer getmaxbyq() {
	return mr.getmaxbyq();
}

public MobileEntity getmaxbyqi(Integer a) {
	return mr.getmaxbyqi(a);
}

public List<MobileEntity> getmaxbyqin(Integer a, Integer b) {
	return mr.getmaxbyqin(a,b);
}

public MobileEntity getpricejp(Integer a) {
	return mr.getpricejp(a);
}

public String getbrandjp(Integer a) {
	return mr.getbrandjp(a);
}

public List<MobileEntity> getjpbt(Integer a, Integer b) {
	return mr.getmaxbyqin(a,b);
}

public Integer getjpsum() {
	return mr.getjpsum();
}

public List<MobileEntity> getexcep(String a) {
	return mr.getexcep(a);
}

public List<MobileEntity> getexcepprice(Integer a) {
	return mr.getexcepprice(a);
}


}
