package io.goorm.jpa.dto.board;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BoardSearchCondition {
  // Board 도메인 특성: 3개 독립 검색 필드
  private String title;        // 제목 검색
  private String content;      // 내용 검색
  private String author;       // 작성자 검색

  // 정렬 옵션
  private String sortBy;       // createdAt,desc / viewCount,desc / title,asc 등

  // 페이징 (선택사항)
  private Integer page;
  private Integer size;
}