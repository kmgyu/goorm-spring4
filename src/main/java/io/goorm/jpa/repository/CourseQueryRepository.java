package io.goorm.jpa.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import io.goorm.jpa.dto.course.CourseSearchCondition;
import io.goorm.jpa.entity.Course;
import io.goorm.jpa.entity.QUser;
import io.goorm.jpa.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import static io.goorm.jpa.entity.QCourse.course;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CourseQueryRepository {

  private final JPAQueryFactory queryFactory;
//
//  /**
//   * 동적 조건으로 강의 검색
//   */
//  public Page<Course> findCoursesByDynamicConditions(
//          CourseSearchCondition condition,
//          Pageable pageable) {
//    User instructor = queryFactory.selectFrom(QUser.user).where(instructorNameContains(condition.getInstructorName())).fetchOne();
//    /*
//    todo : what is instructor mean?
//     */
//    List<Course> content = queryFactory
//            .selectFrom(course)
//            .join(course.instructor)
//            .where(
//                    course.deleted.eq(false),
//                    courseNameContains(condition.getCourseName()),
//                    instructorNameContains(condition.getInstructorName()),
//                    descriptionContains(condition.getDescription())
//                    // ... 기타 조건들
//            )
//            .orderBy(createOrderSpecifier(condition.getSortBy()))
//            .offset(pageable.getOffset())
//            .limit(pageable.getPageSize())
//            .fetch();
//
//    Long total = queryFactory
//            .select(course.count())
//            .from(course)
//            .join(course.instructor)
//            .where(
//                    course.deleted.eq(false),
//                    courseNameContains(condition.getCourseName()),
//                    instructorNameContains(condition.getInstructorName()),
//                    descriptionContains(condition.getDescription())
//            )
//            .fetchOne();
//
//    return new PageImpl<>(content, pageable, total);
//  }
//
//  // 동적 조건을 위한 BooleanExpression 메서드들
//  private BooleanExpression courseNameContains(String courseName) {
//    return courseName != null ? course.name.contains(courseName) : null;
//  }
//
//  private BooleanExpression instructorNameContains(String instructorName) {
//    return instructorName != null ? instructor.fullName.contains(instructorName) : null;
//  }
//
//  private BooleanExpression descriptionContains(String description) {
//    return description != null ? course.description.contains(description) : null;
//  }
//
//  // 전체 검색 (OR 조건) 처리
//  private BooleanExpression allFieldsContains(String keyword) {
//    if (keyword == null) return null;
//    return course.name.contains(keyword)
//            .or(instructor.fullName.contains(keyword))
//            .or(course.description.contains(keyword));
//  }
//
//  // 정렬 조건 생성
//  private OrderSpecifier<?> createOrderSpecifier(String sortBy) {
//    if (sortBy == null) return course.createdAt.desc();
//
//    return switch (sortBy) {
//      case "name" -> course.name.asc();
//      case "nameDesc" -> course.name.desc();
//      case "capacity" -> course.maxStudents.asc();
//      case "capacityDesc" -> course.maxStudents.desc();
//      case "students" -> course.currentStudents.asc();
//      case "studentsDesc" -> course.currentStudents.desc();
//      case "created" -> course.createdAt.asc();
//      case "createdDesc" -> course.createdAt.desc();
//      default -> course.createdAt.desc();
//    };
//  }
}
