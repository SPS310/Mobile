package com.Mobile.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.PathVariable;

import com.Mobile.entity.MobileEntity;

public interface MobileRepository extends JpaRepository<MobileEntity,Integer> {

//get value using Query in Repository interface
@Query(value="select max(price) from mobiletable", nativeQuery=true)
public Integer getmaxbyq();

//get value using Query in Repository interface by given price or input
@Query(value="select * from mobiletable where price=?1", nativeQuery=true)
public MobileEntity getmaxbyqi(Integer a);

@Query(value="select * from mobiletable where price between ?1 and ?2", nativeQuery=true)
public List<MobileEntity> getmaxbyqin(Integer a, Integer b) ;

//get value using JPQL  in Repository interface by given price or input 
@Query(value="select s from MobileEntity s where s.price=?1")
public MobileEntity getpricejp(Integer a) ;

@Query(value="select s.brand from MobileEntity s where s.price=?1")
public String getbrandjp(Integer a);

@Query(value="select p from MobileEntity p where p.price between ?1and ?2")
public List<MobileEntity> getjpbt(Integer a, Integer b); 

@Query(value="select max(p.price) from MobileEntity p")
public Integer getjpsum();

@Query(value="Select s from MobileEntity s where s.brand=?1")
public List<MobileEntity> getexcep(String a);

@Query(value="Select p from MobileEntity p where p.price=?1")
public List<MobileEntity> getexcepprice(Integer a);



}
