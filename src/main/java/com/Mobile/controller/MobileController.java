package com.Mobile.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GlobalExceptionHandler.NameNotFoundException;
import com.GlobalExceptionHandler.PriceNotFountException;
import com.Mobile.entity.MobileEntity;
import com.Mobile.service.MobileService;

@RestController
@RequestMapping (value="/mob/api")

public class MobileController {
	
	
@Autowired
	MobileService ms;

//http://localhost:8787/mob/api/postvalue
//[{"brand":"oppo","price":50000,"size":88.9,"color":"red"},
//{"brand":"vivo","price":40000,"size":56.9,"color":"blue"},
//{"brand":"realme","price":25000,"size":36.9,"color":"green"}]
@PostMapping(value="/postvalue")
	public String postAll(@RequestBody List<MobileEntity> a) {
	return ms.postAll(a);
	}

//getting the all value
//http://localhost:8787/mob/api/gettingAll
@GetMapping(value="/gettingAll")
	public List<MobileEntity> getAllElement() {
		return ms.getAllElement();
	}

//get by id using optional
//http://localhost:8787/mob/api/getbyid/1
@GetMapping(value="/getbyid/{a}")
	public Optional<MobileEntity> getById(@PathVariable Integer a) {
		return ms.getById(a);
	}

//get by id using List
//http://localhost:8787/mob/api/getById/2
@GetMapping(value="/getById/{a}")
	public MobileEntity getbyid(@PathVariable Integer a) {
		return ms.getbyid(a);
	}

//to update or change a value
//[PUT]http://localhost:8787/mob/api/putbyid/4
//{"brand":"samsung","price":45000,"size":88.9,"color":"blue"}
@PutMapping(value="/putbyid/{id}")
public String putvalue(@RequestBody MobileEntity m, @PathVariable Integer id) {
	return ms.putvalue(m,id);
}

//change only a single field using PathVariable
//[PATCH]http://localhost:8787/mob/api/fieldchange/27000/6
@PatchMapping(value="/fieldchange/{price}/{id}")
public String changeField(@PathVariable Integer price, @PathVariable Integer id) {
	return ms.changeField(price,id);
}

//change only a single field using RequestBody
//http://localhost:8787/mob/api/fieldchangereq/3
//{"price":31000}
@PatchMapping(value="/fieldchangereq/{id}")
public String changefiledreq(@RequestBody MobileEntity m, @PathVariable Integer id) {
	return ms.changefiledreq(m,id);
}

//delete by id
//[DELETE]http://localhost:8787/mob/api/deletebyid/4
@DeleteMapping(value="/deletebyid/{id}")
public String deletebyid(@PathVariable Integer id) {
	return ms.deletebyid(id);
}

//deleteall
//[DELETE]http://localhost:8787/mob/api/deleteall
@DeleteMapping(value="/deleteall")
public String deleteall() {
	return ms.deleteall();
}

//Service Class Implementation
//get maximum element
//[GET]http://localhost:8787/mob/api/getmax
@GetMapping(value="/getmax")
public MobileEntity getmax() {
	return ms.getmax();
}

//Service Class Implementation
//sort by BrandName
//http://localhost:8787/mob/api/sortelement
@GetMapping(value="/sortelement")
public List<MobileEntity> sortelement() {
	return ms.sortelement();
}

//Service Class Implementation
//Count color
//http://localhost:8787/mob/api/getcount
@GetMapping(value="/getcount")
public Long getcount() {
	return ms.getcount();
}

//get maximum value using Query in Repository interface
//http://localhost:8787/mob/api/getmaxbyq
@GetMapping(value="/getmaxbyq")
public Integer getmaxbyq() {
	return ms.getmaxbyq();
}

//get value using Query in Repository interface by given price or input
//http://localhost:8787/mob/api/getmaxbyqi/50000
@GetMapping(value="/getmaxbyqi/{a}")
public MobileEntity getmaxbyqi(@PathVariable Integer a) {
	return ms.getmaxbyqi(a);
}

//get value using Query in Repository interface by given of 2 input find values between 30000 to 5000
//http://localhost:8787/mob/api/getmaxbyqin/30000/50000
@GetMapping(value="/getmaxbyqin/{a}/{b}")
public List<MobileEntity> getmaxbyqin(@PathVariable Integer a, @PathVariable Integer b) {
	return ms.getmaxbyqin(a,b);
}

//get value using JPQL in Repository interface by given price or input
//http://localhost:8787/mob/api/getpricejp/30000
@GetMapping(value="/getpricejp/{a}")
public MobileEntity getpricejp(@PathVariable Integer a) {
	return ms.getpricejp(a);
}

//get brand name only using JPQL
//http://localhost:8787/mob/api/getbrandjp/50000
@GetMapping(value="getbrandjp/{a}")
public String getbrandjp(@PathVariable Integer a) {
	return ms.getbrandjp(a);
}

//get all value between 30000 to 50000 using JPQL 
//http://localhost:8787/mob/api/getjpbt/30000/50000
@GetMapping(value="/getjpbt/{a}/{b}")
public List<MobileEntity> getjpbt(@PathVariable Integer a, @PathVariable Integer b) {
	return ms.getmaxbyqin(a,b);
}

//find sum using JPQL
//http://localhost:8787/mob/api/getjpsum
@GetMapping(value="/getjpsum")
public Integer getjpsum() {
	return ms.getjpsum();
}

//To Get Exception when brand is not found
//http://localhost:8787/mob/api/getexcep/oppo		//print value
//http://localhost:8787/mob/api/getexcep/red		//not found
@GetMapping(value="getexcep/{a}")
public List<MobileEntity> getexcep(@PathVariable String a) throws NameNotFoundException {
	return ms.getexcep(a);
}

//To Get Exception when price is not found 
//http://localhost:8787/mob/api/getexcepprice/50000	//print value
//http://localhost:8787/mob/api/getexcepprice/70000	//not found
@GetMapping(value="/getexcepprice/{a}")
public List<MobileEntity> getexcepprice(@PathVariable Integer a) throws PriceNotFountException {
	return ms.getexcepprice(a);
}

}
