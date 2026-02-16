package org.example.phone.dao;

import org.example.phone.entity.Phone;

import java.util.List;

public interface PhoneDao {
    public void addPhone(Phone p);
    public void deletePhoneById(int id);
    public List<Phone> findByBrand(String brand);
    public List<Phone> findAll();
    public List<Phone> sortPhonesByPriceDesc();
    public List<Phone> sortPhonesByPriceAsc();
    public List<Phone> sortPhonesByReleaseDateDesc();
     public List<Phone> sortPhonesByReleaseDateAsc();
     public List<Phone> sortByBrandAsc();
     public List<Phone> sortByBrandDesc();
}
