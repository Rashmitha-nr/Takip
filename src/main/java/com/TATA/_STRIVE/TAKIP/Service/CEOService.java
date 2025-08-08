package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.CEO;
import com.TATA._STRIVE.TAKIP.Repository.CEORepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CEOService {
    @Autowired
    private CEORepository ceoRepository;

    public List<CEO> getalldetails() {
        return ceoRepository.findAll();
    }

    public CEO insert(CEO ceo) {
        return ceoRepository.save(ceo);
    }

    public CEO update(Integer id, CEO ceo1) {
        CEO ceo2=ceoRepository.findById(id).orElse(null);
        ceo2.setName(ceo1.getName());
        ceo2.setEmail(ceo1.getEmail());
         return ceoRepository.save(ceo2);
    }

    public CEO delete(Integer id) {
        CEO ceo3=ceoRepository.findById(id).orElse(null);
        if(ceo3!=null){
            ceoRepository.delete(ceo3);
        }
        return ceo3;

    }
}
