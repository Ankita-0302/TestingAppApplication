package com.Ankita.TestingApp.TestingAppApplication.services.impl;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import com.Ankita.TestingApp.TestingAppApplication.services.DataService;


@Service 

public class DataServiceImplDev implements DataService{
    @Override
    public String getData() {
        return "Dev data";
    }
}
