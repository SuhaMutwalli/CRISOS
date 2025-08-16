package com.example.crisos.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.crisos.model.SOSAlert;

public interface SOSAlertRepository extends MongoRepository<SOSAlert, String> {
}
