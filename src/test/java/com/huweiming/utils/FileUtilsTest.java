package com.huweiming.utils;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.Assert.*;

public class FileUtilsTest {

    @Rule
    public TemporaryFolder tempFolder = new TemporaryFolder();

    @Test
    public void testGetExtension() {
        assertEquals("txt", FileUtils.getExtension("file.txt"));
        assertEquals("java", FileUtils.getExtension("MyClass.java"));
        assertEquals("", FileUtils.getExtension("noextension"));
        assertNull(FileUtils.getExtension(null));
    }

    @Test
    public void testGetNameWithoutExtension() {
        assertEquals("file", FileUtils.getNameWithoutExtension("file.txt"));
        assertEquals("MyClass", FileUtils.getNameWithoutExtension("MyClass.java"));
        assertEquals("noext", FileUtils.getNameWithoutExtension("noext"));
    }

    @Test
    public void testWriteAndRead() throws IOException {
        File file = tempFolder.newFile("test.txt");
        Path path = file.toPath();
        FileUtils.writeString(path, "hello world");
        assertEquals("hello world", FileUtils.readToString(path));
    }

    @Test
    public void testExists() throws IOException {
        File file = tempFolder.newFile("exists.txt");
        assertTrue(FileUtils.exists(file.toPath()));
        assertFalse(FileUtils.exists(tempFolder.getRoot().toPath().resolve("nope.txt")));
    }
}
