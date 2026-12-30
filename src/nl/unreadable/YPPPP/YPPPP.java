package nl.unreadable.YPPPP;

import java.io.File;
import java.io.InputStream;
import java.io.IOException;
import java.nio.file.Files;

public class YPPPP {

	public static void main(String[] args) {
		// Copy template files if they don't exist
		copyTemplateIfNotExists(new File("preferences.xml"));
		copyTemplateIfNotExists(new File("ships.xml"));

		YPPPPView view = new YPPPPView();
		new YPPPPController(view);
		view.setVisible(true);
	}

	static void copyTemplateIfNotExists(File file) {
		String filename = file.getName();
		if (!file.exists()) {
			try (InputStream in = YPPPP.class.getResourceAsStream("/templates/" + filename)) {
				if (in == null) {
					System.err.println("Warning: Template file not found in JAR: " + filename);
					return;
				}
				Files.copy(in, file.toPath());
				System.out.println("Created " + filename + " from template");
			} catch (IOException e) {
				System.err.println("Error creating " + filename + ": " + e.getMessage());
			}
		}
	}

}
