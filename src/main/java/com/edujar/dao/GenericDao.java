package com.edujar.dao;

import com.edujar.exception.CoursePlatformException;
import java.util.List;
import java.util.Optional;

public interface GenericDao<T, ID> {
    Optional<T> findById(ID id) throws CoursePlatformException;
    List<T> findAll() throws CoursePlatformException;
    T save(T entity) throws CoursePlatformException;
}