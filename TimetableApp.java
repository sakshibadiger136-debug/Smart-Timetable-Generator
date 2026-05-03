package iotclass;

import java.util.*;

class Subject {
    String name, teacher, room;

    Subject(String name, String teacher, String room)
    {
        this.name = name;
        this.teacher = teacher;
        this.room = room;
    }
}

class Timetable {

    String[] slots = {"9 AM", "10 AM", "11 AM", "12 PM", "2 PM", "3 PM"};
    Subject[] subjects;
    String[] assigned;
    boolean[] used;

    Timetable(Subject[] subjects) {
        this.subjects = subjects;
        assigned = new String[subjects.length];
        used = new boolean[slots.length];
    }

    boolean isSafe(int subIndex, int slotIndex) {

        if (used[slotIndex]) return false;

        for (int i = 0; i < subIndex; i++) {
            if (assigned[i] != null && assigned[i].equals(slots[slotIndex]))
            {
                if (subjects[i].teacher.equals(subjects[subIndex].teacher))
                    return false;

                if (subjects[i].room.equals(subjects[subIndex].room))
                    return false;
            }
        }
        return true;
    }

    boolean assignSlot(int subIndex)
    {
        if (subIndex == subjects.length)
            return true;

        for (int i = 0; i < slots.length; i++)
        {
            if (isSafe(subIndex, i)) {
                assigned[subIndex] = slots[i];
                used[i] = true;

                if (backtrack(subIndex + 1))
                    return true;

                assigned[subIndex] = null;
                used[i] = false;
            }
        }
        return false;
    }

    boolean backtrack(int index)
    {
        return assignSlot(index);
    }

    void generateTimetable() {

        System.out.println("\n--- Smart Timetable ---\n");

        if (backtrack(0)) {

            System.out.printf("%-12s %-15s %-10s %-10s\n",
                    "Subject", "Teacher", "Room", "Slot");

            System.out.println("----------------------------------------------");

            for (int i = 0; i < subjects.length; i++) {
                System.out.printf("%-12s %-15s %-10s %-10s\n",
                        subjects[i].name,
                        subjects[i].teacher,
                        subjects[i].room,
                        assigned[i]);
            }

        } else {
            System.out.println("No valid timetable found.");
        }
    }
}

public class TimetableApp {
    public static void main(String[] args) {

        Subject[] subjects = {
                new Subject("Java", "Sheela", "501"),
                new Subject("AI ML", "Ravi", "502"),
                new Subject("Networks", "Anitha", "501"),
                new Subject("DBMS", "Harshitha", "503"),
                new Subject("OS", "Vijay", "504")
        };

        Timetable t = new Timetable(subjects);
        t.generateTimetable();
    }
}