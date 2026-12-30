package nl.unreadable.YPPPP;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import static org.junit.Assert.*;

public class YPPPPTest {
	@Rule
	public TemporaryFolder folder = new TemporaryFolder();

	@Test
	public void missingTemplateDoesNotCreateAnEmptyFile() {
		File target = new File(folder.getRoot(), "missing.xml");
		YPPPP.copyTemplateIfNotExists(target);
		assertFalse(target.exists());
	}

	@Test
	public void copiesBundledTemplateOnFirstRun() throws IOException {
		File target = new File(folder.getRoot(), "ships.xml");
		YPPPP.copyTemplateIfNotExists(target);
		assertArrayEquals(Files.readAllBytes(Paths.get("ships.xml")), Files.readAllBytes(target.toPath()));
	}

	@Test
	public void leavesExistingFileAlone() throws IOException {
		File target = folder.newFile("preferences.xml");
		byte[] custom = {1, 2, 3};
		Files.write(target.toPath(), custom);
		YPPPP.copyTemplateIfNotExists(target);
		assertArrayEquals(custom, Files.readAllBytes(target.toPath()));
	}
}
