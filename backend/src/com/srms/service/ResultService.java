package com.srms.service;

import com.srms.model.Result;
import com.srms.repository.ResultRepository;

public class ResultService {
    private final ResultRepository repo = new ResultRepository();

    public void saveOrUpdateResult(Result r) throws Exception {
        repo.upsert(r);
    }
}

