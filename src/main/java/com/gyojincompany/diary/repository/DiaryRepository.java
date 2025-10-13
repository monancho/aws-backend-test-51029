package com.gyojincompany.diary.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gyojincompany.diary.entity.Diary;

public interface DiaryRepository extends JpaRepository<Diary, Long>{

}
