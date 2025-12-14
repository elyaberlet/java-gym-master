package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();


    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        Coach coach = trainingSession.getCoach();

        if (!timetable.containsKey(day)) {
            timetable.put(day, new TreeMap<>());
        }

        if (!timetable.get(day).containsKey(time)) {
            timetable.get(day).put(time, new ArrayList<>());
        }
        for (TrainingSession existing : timetable.get(day).get(time)) {
            if (existing.getCoach().equals(coach)) {
                System.out.println("Тренер " + coach.getSurname() + " " + coach.getName() + " в это время уже занят.");
                return;
            }
        }
        timetable.get(day).get(time).add(trainingSession);
    }


    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        Map<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);
        if (daySchedule == null) {
            System.out.println("В этот день нет тренировок");
            return new ArrayList<>();
        }
        List<TrainingSession> result = new ArrayList<>();
        for (List<TrainingSession> sessions : daySchedule.values()) {
            result.addAll(sessions);
        }
        return result;
    }


    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        Map<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);
        if (daySchedule == null) {
            System.out.println("В этот день нет тренировок");
            return new ArrayList<>();
        }

        List<TrainingSession> timeSchedule = daySchedule.get(timeOfDay);
        if (timeSchedule == null) {
            System.out.println("В это время нет тренировок");
            return new ArrayList<>();
        }
        return new ArrayList<>(timeSchedule);
    }

    public List<Map.Entry<String, Integer>> getCountByCoaches() {
        Map<String, Integer> coachCount = getStringIntegerMap();

        List<Map.Entry<String, Integer>> sortedCoachCount = new ArrayList<>(coachCount.entrySet());
        sortedCoachCount.sort(new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });
        return sortedCoachCount;
    }

    private Map<String, Integer> getStringIntegerMap() {
        Map<String, Integer> coachCount = new HashMap<>();
        for (Map<TimeOfDay, List<TrainingSession>> dayShedule : timetable.values()) {
            for (List<TrainingSession> sessions : dayShedule.values()) {
                for (TrainingSession session : sessions) {
                  Coach coach = session.getCoach();
                  String coachKey = coach.getSurname() + " " + coach.getName() + " " + coach.getMiddleName();
                  coachCount.put(coachKey, coachCount.getOrDefault(coachKey,0) + 1);
                }
            }
        }
        return coachCount;
    }
}