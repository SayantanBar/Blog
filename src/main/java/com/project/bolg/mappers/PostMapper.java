package com.project.bolg.mappers;

import com.project.bolg.DTOs.CreatePostRequestDto;
import com.project.bolg.DTOs.PostDto;
import com.project.bolg.DTOs.UpdatePostRequestDto;
import com.project.bolg.domain.UpdatePostRequest;
import com.project.bolg.domain.entity.CreatePostRequest;
import com.project.bolg.domain.entity.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PostMapper {

    @Mapping(target = "author", source = "author")
    @Mapping(target = "category", source = "category")
    @Mapping(target = "tags", source = "tags")
    PostDto toDto(Post post);

    CreatePostRequest toCreatePostRequest(CreatePostRequestDto dto);
    UpdatePostRequest toUpdatePostRequest(UpdatePostRequestDto dto);
}
