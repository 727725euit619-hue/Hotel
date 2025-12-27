package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    @Autowired
    private RoomCategoryRepo repo;

    @Override
    public RoomCategory addCategory(RoomCategory category) {
        return repo.save(category);
    }

    @Override
    public List<RoomCategory> getAll() {
        return repo.findAll();
    }

    @Override
    public RoomCategory getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Room category not found"));
    }

    @Override
    public RoomCategory update(Long id, RoomCategory category) {
        RoomCategory existing = getById(id);
        existing.setCategoryName(category.getCategoryName());
        return repo.save(existing);
    }

    @Override
    public Page<RoomCategory> getPaginated(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}
