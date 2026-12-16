package Map;

import java.io.Serializable;
import java.util.Objects;

public class UserAccount implements Serializable{

	private String username;
	private String password;

	public UserAccount(String username, String password) {
		this.username = username;
		this.password = password;
	}

	public String getUsername() {
		return this.username;
	}

	public String getPassword() {
		return this.password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String toString() {
		return this.username;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof UserAccount) {
			UserAccount user = (UserAccount) obj;
			return user.getUsername().equals(this.username);
		}
		return false;
	}
	
	@Override
    public int hashCode() {
        return Objects.hash(username);
    }

	private static final long serialVersionUID = 1L;
}
