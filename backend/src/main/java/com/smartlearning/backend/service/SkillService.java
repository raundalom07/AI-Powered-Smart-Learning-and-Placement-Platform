package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.Skill;

import java.util.List;
import java.util.Optional;

public interface SkillService {

    Skill saveSkill(Skill skill);

    List<Skill> getAllSkills();

    Optional<Skill> getSkillById(Long id);

    Skill updateSkill(Long id, Skill skill);

    void deleteSkill(Long id);
}