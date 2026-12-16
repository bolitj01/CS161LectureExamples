package Map;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * A Command Line Interface for a map of users
 */

public class UserSetCLI {

	private static final String USER_FILE = "src/main/resources/Map/users.ser";
	private static HashMap<String, UserAccount> users;

	public static void main(String[] args) {

		users = loadUsers();

		System.out.println("""
				Welcome to the User Map Command Line Interface!
				Commands:
				- create <username> <password>
				- login <username> <password>
				- delete <username>
				- users
				- hashes
				- save
				- exit""");

		Scanner scanner = new Scanner(System.in);
		String command = "";
		String[] commandParts;
		while (!command.equals("exit")) {
			command = scanner.nextLine();
			commandParts = command.split(" ");
			switch (commandParts[0]) {
				case "create" -> {
					createUser(commandParts[1], commandParts[2]);
				}
				case "login" -> {
					login(commandParts[1], commandParts[2]);
				}
				case "delete" -> {
					deleteUser(commandParts[1]);
				}
				case "users" -> {
					printUsers();
				}
				case "save" -> {
					saveUsers();
				}
				case "hashes" -> {
					printHashes();
				}
				case "exit" -> {
					scanner.close();
				}
				default -> {
					System.out.println("Invalid command");
				}
			}
		}
	}

	public static void printUsers() {
		System.out.println("Users:" + users.values());
	}

	public static void printHashes() {
		for (UserAccount user : users.values()) {
			System.out.println(user.hashCode());
		}
	}

	public static void createUser(String username, String password) {
		if (users.containsKey(username)) {
			System.out.println("User " + username + " already exists");
			return;
		}
		users.put(username, new UserAccount(username, hashPassword(password)));
		System.out.println("User " + username + " created");
	}

	public static boolean login(String username, String password) {
		UserAccount user = users.get(username);
		if (user != null && user.getPassword().equals(hashPassword(password))) {
			System.out.println("Correct credentials for " + username);
			return true;
		}
		System.out.println("Incorrect credentials for " + username);
		return false;
	}

	public static void deleteUser(String username) {
		if (users.remove(username) != null) {
			System.out.println("User " + username + " deleted");
		} else {
			System.out.println("User " + username + " not found");
		}
	}

	public static void saveUsers() {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_FILE))) {
			oos.writeObject(users);
			System.out.println("Users saved");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static HashMap<String, UserAccount> loadUsers() {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USER_FILE))) {
			Object savedUsers = ois.readObject();
			HashMap<String, UserAccount> loadedUsers = new HashMap<>();
			if (savedUsers instanceof HashMap<?, ?> userMap) {
				for (Map.Entry<?, ?> entry : userMap.entrySet()) {
					if (!(entry.getKey() instanceof String username)
							|| !(entry.getValue() instanceof UserAccount user)
							|| !username.equals(user.getUsername())) {
						throw new IOException("Invalid user in saved map");
					}
					loadedUsers.put(username, user);
				}
			} else {
				throw new IOException("Unsupported saved user format");
			}
			System.out.println("Users loaded");
			return loadedUsers;
		} catch (FileNotFoundException e) {
			System.out.println("No user file. Creating new user map.");
			return new HashMap<>();
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("Could not load saved users", e);
		} catch (IOException e) {
			throw new UncheckedIOException("Could not load saved users", e);
		}
	}

	public static String hashPassword(String password) {
		return Integer.toString(password.hashCode());
	}
}
