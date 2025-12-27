package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {

    RoomCategory addCategory(RoomCategory category);

    List<RoomCategory> getAll();

    RoomCategory getById(Long id);

    RoomCategory update(Long id, RoomCategory category);

    Page<RoomCategory> getPaginated(int page, int size);
}
