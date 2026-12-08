package com.example.ayush.project.MirrorAndMuse.common.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Sort;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListResponse<T>{
    private List<T> content;
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Sort sortBy;
    private Integer totalPages;
    private boolean lastPage;
}
