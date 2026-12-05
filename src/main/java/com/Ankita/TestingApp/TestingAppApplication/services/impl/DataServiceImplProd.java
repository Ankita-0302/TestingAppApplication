package com.Ankita.TestingApp.TestingAppApplication.services.impl;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import com.Ankita.TestingApp.TestingAppApplication.services.DataService;


@Service 
@Profile("prod")
public class DataServiceImplProd implements DataService{
    @Override
    public String getData() {
        return "Prod data";
    }
}