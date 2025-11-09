package com.education.platform;

import com.education.platform.entities.*;
import com.education.platform.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final TagRepository tagRepository;
    private final CourseModuleRepository courseModuleRepository;
    private final CourseReviewRepository courseReviewRepository;
    private final LessonRepository lessonRepository;
    private final AssignmentRepository assignmentRepository;
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final AnswerOptionRepository answerOptionRepository;

    public DataInitializer(UserRepository userRepository,
                           CourseRepository courseRepository,
                           CategoryRepository categoryRepository,
                           EnrollmentRepository enrollmentRepository,
                           TagRepository tagRepository,
                           CourseModuleRepository courseModuleRepository,
                           CourseReviewRepository courseReviewRepository,
                           LessonRepository lessonRepository,
                           AssignmentRepository assignmentRepository,
                           QuizRepository quizRepository,
                           QuestionRepository questionRepository,
                           AnswerOptionRepository answerOptionRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.categoryRepository = categoryRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.tagRepository = tagRepository;
        this.courseModuleRepository = courseModuleRepository;
        this.courseReviewRepository = courseReviewRepository;
        this.lessonRepository = lessonRepository;
        this.assignmentRepository = assignmentRepository;
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.answerOptionRepository = answerOptionRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        createTestUsers();
        createCategories();
        createTags();
        createCourses();
        createCourseModules();
        createLessons();
        createAssignments();
        createQuizWithQuestions();
        createEnrollments();
        createReviews();
    }

    private void createTestUsers() {
        if (userRepository.count() == 0) {
            User student = new User("Иван Петров", "ivan@example.com", Role.STUDENT);
            User teacher = new User("Мария Сидорова", "maria@example.com", Role.TEACHER);
            User admin = new User("Админ Админов", "admin@example.com", Role.ADMIN);

            userRepository.save(student);
            userRepository.save(teacher);
            userRepository.save(admin);

            System.out.println("Тестовые пользователи созданы!");
        }
    }

    private void createCategories() {
        if (categoryRepository.count() == 0) {
            Category programming = new Category("Программирование", "Курсы по программированию");
            Category design = new Category("Дизайн", "Курсы по дизайну");
            Category marketing = new Category("Маркетинг", "Курсы по маркетингу");

            categoryRepository.save(programming);
            categoryRepository.save(design);
            categoryRepository.save(marketing);

            System.out.println("Категории созданы!");
        }
    }

    private void createTags() {
        if (tagRepository.count() == 0) {
            Tag javaTag = new Tag("Java");
            Tag springTag = new Tag("Spring");
            Tag beginnerTag = new Tag("Для начинающих");
            Tag webTag = new Tag("Веб-разработка");

            tagRepository.save(javaTag);
            tagRepository.save(springTag);
            tagRepository.save(beginnerTag);
            tagRepository.save(webTag);

            System.out.println("Теги созданы!");
        }
    }

    private void createCourses() {
        if (courseRepository.count() == 0) {
            var teacherOpt = userRepository.findByEmail("maria@example.com");
            var programmingOpt = categoryRepository.findByName("Программирование");
            var javaTagOpt = tagRepository.findByName("Java");
            var beginnerTagOpt = tagRepository.findByName("Для начинающих");

            if (teacherOpt.isPresent() && programmingOpt.isPresent() &&
                    javaTagOpt.isPresent() && beginnerTagOpt.isPresent()) {

                Course javaCourse = new Course("Java для начинающих",
                        "Изучение Java с нуля", teacherOpt.get());
                javaCourse.setCategory(programmingOpt.get());
                javaCourse.setStartDate(LocalDate.now().plusDays(7));
                javaCourse.setDuration(12);
                javaCourse.setIsPublished(true);
                javaCourse.getTags().add(javaTagOpt.get());
                javaCourse.getTags().add(beginnerTagOpt.get());

                courseRepository.save(javaCourse);
                System.out.println("Курсы созданы!");
            }
        }
    }

    private void createCourseModules() {
        if (courseModuleRepository.count() == 0) {
            List<Course> publishedCourses = courseRepository.findByIsPublishedTrue();
            if (!publishedCourses.isEmpty()) {
                Course javaCourse = publishedCourses.get(0);

                CourseModule basics = new CourseModule("Основы Java", "Базовые концепции языка", 1, javaCourse);
                CourseModule oop = new CourseModule("ООП в Java", "Объектно-ориентированное программирование", 2, javaCourse);
                CourseModule collections = new CourseModule("Коллекции", "Работа с коллекциями данных", 3, javaCourse);

                courseModuleRepository.save(basics);
                courseModuleRepository.save(oop);
                courseModuleRepository.save(collections);

                System.out.println("Модули созданы!");
            }
        }
    }

    private void createLessons() {
        if (lessonRepository.count() == 0) {
            List<Course> publishedCourses = courseRepository.findByIsPublishedTrue();
            if (!publishedCourses.isEmpty()) {
                Course javaCourse = publishedCourses.get(0);
                List<CourseModule> modules = courseModuleRepository.findByCourseOrderByOrderIndex(javaCourse);

                if (!modules.isEmpty()) {
                    CourseModule basics = modules.get(0);

                    Lesson lesson1 = new Lesson("Введение в Java", "Основные концепции языка Java", 1, basics);
                    Lesson lesson2 = new Lesson("Переменные и типы данных", "Работа с переменными в Java", 2, basics);

                    lessonRepository.save(lesson1);
                    lessonRepository.save(lesson2);

                    System.out.println("Уроки созданы!");
                }
            }
        }
    }

    private void createAssignments() {
        if (assignmentRepository.count() == 0) {
            List<Lesson> lessons = lessonRepository.findAll();
            if (!lessons.isEmpty()) {
                Lesson firstLesson = lessons.get(0);

                Assignment assignment = new Assignment("Первая программа",
                        "Напишите программу 'Hello World' на Java", firstLesson);
                assignment.setDueDate(LocalDateTime.now().plusDays(14));

                assignmentRepository.save(assignment);
                System.out.println("Задание создано!");
            }
        }
    }

    private void createQuizWithQuestions() {
        if (quizRepository.count() == 0) {
            List<Course> publishedCourses = courseRepository.findByIsPublishedTrue();
            if (!publishedCourses.isEmpty()) {
                Course javaCourse = publishedCourses.get(0);
                List<CourseModule> modules = courseModuleRepository.findByCourseOrderByOrderIndex(javaCourse);

                if (!modules.isEmpty()) {
                    CourseModule basics = modules.get(0);

                    Quiz quiz = new Quiz("Тест по основам Java", "Проверка знаний базовых концепций", basics);
                    quiz.setTimeLimitMinutes(30);
                    quizRepository.save(quiz);

                    // Создаем вопросы для теста
                    Question question1 = new Question("Что такое JVM?", QuestionType.SINGLE_CHOICE, quiz);
                    questionRepository.save(question1);

                    // Создаем варианты ответов
                    AnswerOption option1 = new AnswerOption("Java Virtual Machine", true, question1);
                    AnswerOption option2 = new AnswerOption("Java Visual Module", false, question1);
                    AnswerOption option3 = new AnswerOption("Java Version Manager", false, question1);

                    answerOptionRepository.save(option1);
                    answerOptionRepository.save(option2);
                    answerOptionRepository.save(option3);

                    System.out.println("Тест создан!");
                }
            }
        }
    }

    private void createEnrollments() {
        if (enrollmentRepository.count() == 0) {
            var studentOpt = userRepository.findByEmail("ivan@example.com");
            List<Course> publishedCourses = courseRepository.findByIsPublishedTrue();

            if (studentOpt.isPresent() && !publishedCourses.isEmpty()) {
                Enrollment enrollment = new Enrollment(studentOpt.get(), publishedCourses.get(0));
                enrollmentRepository.save(enrollment);
                System.out.println("Запись на курс создана!");
            }
        }
    }

    private void createReviews() {
        if (courseReviewRepository.count() == 0) {
            var studentOpt = userRepository.findByEmail("ivan@example.com");
            List<Course> publishedCourses = courseRepository.findByIsPublishedTrue();

            if (studentOpt.isPresent() && !publishedCourses.isEmpty()) {
                CourseReview review = new CourseReview(publishedCourses.get(0), studentOpt.get(), 5,
                        "Отличный курс! Все понятно объясняют.");
                courseReviewRepository.save(review);
                System.out.println("Отзыв создан!");
            }
        }
    }
}