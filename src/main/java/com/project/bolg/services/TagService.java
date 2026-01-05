package com.project.bolg.services;


import com.project.bolg.domain.entity.Tag;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface TagService {
    List<Tag> getTags();

    List<Tag> createTags(Set<String> tagNames);

    void deleteTags(UUID id);

    Tag getTagById(UUID id);
    List<Tag> getTagByIds(Set<UUID> ids);
}
