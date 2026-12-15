package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        Map<TimeOfDay, List<TrainingSession>> mondaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assertions.assertEquals(1, mondaySessions.size(),
                "За понедельник должно быть одно время с занятием");
        Assertions.assertTrue(mondaySessions.containsKey(new TimeOfDay(13, 0)),
                "Занятие должно быть в 13:00");
        Assertions.assertEquals(1, mondaySessions.get(new TimeOfDay(13, 0)).size(),
                "В 13:00 должно быть одно занятие");

        Map<TimeOfDay, List<TrainingSession>> tuesdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assertions.assertTrue(tuesdaySessions.isEmpty(),
                "За вторник занятий быть не должно");
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));
        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        Map<TimeOfDay, List<TrainingSession>> mondaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assertions.assertEquals(1, mondaySessions.size(),
                "За понедельник должно быть одно время с занятием");

        Map<TimeOfDay, List<TrainingSession>> thursdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        Assertions.assertEquals(2, thursdaySessions.size(),
                "За четверг должно быть два времени с занятиями");

        List<TimeOfDay> times = new ArrayList<>(thursdaySessions.keySet());
        Assertions.assertEquals(new TimeOfDay(13, 0), times.get(0),
                "Первое занятие в четверг должно быть в 13:00");
        Assertions.assertEquals(new TimeOfDay(20, 0), times.get(1),
                "Второе занятие в четверг должно быть в 20:00");

        Map<TimeOfDay, List<TrainingSession>> tuesdaySessions =
                timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assertions.assertTrue(tuesdaySessions.isEmpty(),
                "За вторник занятий быть не должно");
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> mondayAt13 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        Assertions.assertEquals(1, mondayAt13.size(),
                "В понедельник в 13:00 должно быть одно занятие");

        List<TrainingSession> mondayAt14 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        Assertions.assertTrue(mondayAt14.isEmpty(),
                "В понедельник в 14:00 занятий быть не должно");
    }
    @Test
    void testGetCountByCoachesSingleCoach() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group group = new Group("Акробатика", Age.CHILD, 60);

        timetable.addNewTrainingSession(new TrainingSession(group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group, coach, DayOfWeek.WEDNESDAY, new TimeOfDay(13, 0)));

        List<Map.Entry<Coach, Integer>> result = timetable.getCountByCoaches();
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(coach, result.get(0).getKey());
        Assertions.assertEquals(2, result.get(0).getValue());
    }

    @Test
    void testGetCountByCoachesMultipleCoachesSortedDescending() {
        Timetable timetable = new Timetable();
        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coach2 = new Coach("Семёнов", "Владимир", "Константинович");
        Group group = new Group("Акробатика", Age.CHILD, 60);

        // coach1 — 3 тренировки
        timetable.addNewTrainingSession(new TrainingSession(group, coach1, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group, coach1, DayOfWeek.WEDNESDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group, coach1, DayOfWeek.FRIDAY, new TimeOfDay(13, 0)));

        // coach2 — 1 тренировка
        timetable.addNewTrainingSession(new TrainingSession(group, coach2, DayOfWeek.TUESDAY, new TimeOfDay(10, 0)));

        List<Map.Entry<Coach, Integer>> result = timetable.getCountByCoaches();
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals(coach1, result.get(0).getKey(), "Первым должен быть тренер с большим количеством");
        Assertions.assertEquals(3, result.get(0).getValue());
        Assertions.assertEquals(coach2, result.get(1).getKey());
        Assertions.assertEquals(1, result.get(1).getValue());
    }

    @Test
    void testGetCountByCoachesEmptyTimetable() {
        Timetable timetable = new Timetable();
        List<Map.Entry<Coach, Integer>> result = timetable.getCountByCoaches();
        Assertions.assertTrue(result.isEmpty(), "Для пустого расписания список должен быть пуст");
    }

    @Test
    void testGetCountByCoachesSameCoachDifferentGroups() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group childGroup = new Group("Акробатика для детей", Age.CHILD, 60);
        Group adultGroup = new Group("Акробатика для взрослых", Age.ADULT, 90);

        timetable.addNewTrainingSession(new TrainingSession(childGroup, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(adultGroup, coach, DayOfWeek.MONDAY, new TimeOfDay(20, 0)));

        List<Map.Entry<Coach, Integer>> result = timetable.getCountByCoaches();
        Assertions.assertEquals(1, result.size(), "Один тренер — одна запись");
        Assertions.assertEquals(2, result.get(0).getValue(), "Тренер ведёт две тренировки");
    }
}
