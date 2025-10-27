package org.example;

import org.junit.Test;

import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.Assert.*;

public class TestUserStatus {

    @Test
    public void testLoadAndAccess() {
        UserStatus userStatus = new UserStatus("test.db");

        assertEquals("123", userStatus.getById("123").getChatId());
        assertFalse(userStatus.getById("123").isMenu());
        assertEquals("test_quiz", userStatus.getById("123").getNameQuiz());
        assertEquals("status №1", userStatus.getById("123").getStatusQuiz());
        assertEquals(0, userStatus.getById("123").getIndexQuiz());
        assertArrayEquals(new long[] {0, 1, 2, 3}, userStatus.getById("123").getAllScore());
    }

    @Test
    public void testSave() {
        UserStatus userStatus = new UserStatus("test_save.db");

        userStatus.add(new UserData("123", false, "test_quiz",
                "status №1", 0, new long[] {0, 1, 2, 3}));

        userStatus.add(new UserData("12345", false, "test_quiz",
                "status №2", 0, new long[] {3, 2, 1, 0}));

        userStatus.save();

        UserStatus userStatusToTest = new UserStatus("test_save.db");

        assertEquals("123", userStatusToTest.getById("123").getChatId());
        assertFalse(userStatusToTest.getById("123").isMenu());
        assertEquals("test_quiz", userStatusToTest.getById("123").getNameQuiz());
        assertEquals("status №1", userStatusToTest.getById("123").getStatusQuiz());
        assertEquals(0, userStatusToTest.getById("123").getIndexQuiz());
        assertArrayEquals(new long[] {0, 1, 2, 3}, userStatusToTest.getById("123").getAllScore());

        assertEquals("12345", userStatusToTest.getById("12345").getChatId());
        assertEquals("status №2", userStatusToTest.getById("12345").getStatusQuiz());
        assertArrayEquals(new long[] {3, 2, 1, 0}, userStatusToTest.getById("12345").getAllScore());

        try {
            Files.deleteIfExists(Paths.get("test_save.db"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testAddAndGet() {
        UserStatus userStatus = new UserStatus("test_save.db");

        userStatus.add(new UserData("123", false, "test_quiz",
                "status №1", 0, new long[] {0, 1, 2, 3}));

        userStatus.add(new UserData("12345", false, "test_quiz",
                "status №2", 0, new long[] {3, 2, 1, 0}));


        assertEquals("123", userStatus.getById("123").getChatId());
        assertFalse(userStatus.getById("123").isMenu());
        assertEquals("test_quiz", userStatus.getById("123").getNameQuiz());
        assertEquals("status №1", userStatus.getById("123").getStatusQuiz());
        assertEquals(0, userStatus.getById("123").getIndexQuiz());
        assertArrayEquals(new long[] {0, 1, 2, 3}, userStatus.getById("123").getAllScore());

        assertEquals("12345", userStatus.getById("12345").getChatId());
        assertEquals("status №2", userStatus.getById("12345").getStatusQuiz());
        assertArrayEquals(new long[] {3, 2, 1, 0}, userStatus.getById("12345").getAllScore());

        try {
            Files.deleteIfExists(Paths.get("test_save.db"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
