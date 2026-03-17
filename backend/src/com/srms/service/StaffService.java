package com.srms.service;

import com.srms.model.Staff;
import com.srms.repository.StaffRepository;

import java.util.List;

public class StaffService {

    private final StaffRepository repo = new StaffRepository();

    public List<Staff> getAllStaff() throws Exception {
        return repo.findAll();
    }

    public Staff getByUserId(int userId) throws Exception {
        return repo.findByUserId(userId);
    }
}

