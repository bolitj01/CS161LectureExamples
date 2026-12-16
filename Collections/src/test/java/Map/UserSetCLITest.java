package Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ObjectInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class UserSetCLITest {

	@TempDir
	public Path directory;

	private Path userFile() throws Exception {
		Path file = directory.resolve("src").resolve("main").resolve("resources").resolve("Map").resolve("users.ser");
		Files.createDirectories(file.getParent());
		return file;
	}

	private String runCli(String commands) throws Exception {
		String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
		String classes = Path.of(UserSetCLI.class.getProtectionDomain().getCodeSource().getLocation().toURI()).toString();
		Process process = new ProcessBuilder(java, "-cp", classes, UserSetCLI.class.getName())
				.directory(directory.toFile())
				.redirectErrorStream(true)
				.start();
		try (var input = process.getOutputStream()) {
			input.write(commands.getBytes(StandardCharsets.UTF_8));
		}
		String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
		assertEquals(0, process.waitFor(), output);
		return output;
	}

	@Test
	public void createsAndDeletesUsersByUsername() throws Exception {
		Path file = userFile();
		String output = runCli("create alice first\ncreate alice second\nlogin alice first\n"
				+ "login alice second\nlogin missing first\nusers\nsave\ndelete alice\ndelete alice\nexit\n");
		assertTrue(output.contains("User alice already exists"), output);
		assertTrue(output.contains("Correct credentials for alice"), output);
		assertTrue(output.contains("Incorrect credentials for alice"), output);
		assertTrue(output.contains("Incorrect credentials for missing"), output);
		assertTrue(output.contains("Users:[alice]"), output);
		assertTrue(output.contains("User alice deleted"), output);
		assertTrue(output.contains("User alice not found"), output);
		try (ObjectInputStream input = new ObjectInputStream(Files.newInputStream(file))) {
			HashMap<?, ?> users = assertInstanceOf(HashMap.class, input.readObject());
			UserAccount alice = assertInstanceOf(UserAccount.class, users.get("alice"));
			assertEquals(UserSetCLI.hashPassword("first"), alice.getPassword());
		}
		String reloaded = runCli("login alice first\ndelete alice\nsave\nexit\n");
		assertTrue(reloaded.contains("Correct credentials for alice"), reloaded);
		assertTrue(runCli("login alice first\nexit\n").contains("Incorrect credentials for alice"));
	}

}
