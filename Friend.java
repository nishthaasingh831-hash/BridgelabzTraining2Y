class Friend {
    int friendId;
    Friend next;

    Friend(int id) {
        friendId = id;
        next = null;
    }
}

class User {
    int userId, age;
    String name;
    Friend friends;
    User next;

    User(int id, String name, int age) {
        userId = id;
        this.name = name;
        this.age = age;
        friends = null;
        next = null;
    }
}

public class Main {
    static User head = null;

    // Add a new user
    static void addUser(int id, String name, int age) {
        User newUser = new User(id, name, age);

        if (head == null) {
            head = newUser;
        } else {
            User temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newUser;
        }
    }

    // Find user by ID
    static User findUser(int id) {
        User temp = head;

        while (temp != null) {
            if (temp.userId == id) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    // Add friend connection
    static void addFriend(int id1, int id2) {
        User u1 = findUser(id1);
        User u2 = findUser(id2);

        if (u1 == null || u2 == null || id1 == id2) {
            System.out.println("Invalid user");
            return;
        }

        if (hasFriend(u1, id2)) {
            System.out.println("Friend connection already exists");
            return;
        }

        addFriendId(u1, id2);
        addFriendId(u2, id1);

        System.out.println("Friend connection added");
    }

    // Check if friend already exists
    static boolean hasFriend(User user, int id) {
        Friend temp = user.friends;

        while (temp != null) {
            if (temp.friendId == id) return true;
            temp = temp.next;
        }
        return false;
    }

    // Add friend ID to user's friend list
    static void addFriendId(User user, int id) {
        Friend newNode = new Friend(id);

        if (user.friends == null) {
            user.friends = newNode;
        } else {
            Friend temp = user.friends;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    // Remove friend ID
    static void removeFriendId(User user, int id) {
        Friend temp = user.friends;
        Friend prev = null;

        while (temp != null && temp.friendId != id) {
            prev = temp;
            temp = temp.next;
        }

        if (temp != null) {
            if (prev == null) {
                user.friends = temp.next;
            } else {
                prev.next = temp.next;
            }
        }
    }

    // Remove friend connection
    static void removeFriend(int id1, int id2) {
        User u1 = findUser(id1);
        User u2 = findUser(id2);

        if (u1 == null || u2 == null ||
                !hasFriend(u1, id2)) {
            System.out.println("Connection not found");
            return;
        }

        removeFriendId(u1, id2);
        removeFriendId(u2, id1);

        System.out.println("Friend connection removed");
    }

    // Display all friends of a user
    static void displayFriends(int id) {
        User user = findUser(id);

        if (user == null) {
            System.out.println("User not found");
            return;
        }

        System.out.println("Friends of " + user.name + ":");

        Friend temp = user.friends;

        if (temp == null) {
            System.out.println("No friends");
            return;
        }

        while (temp != null) {
            User friend = findUser(temp.friendId);

            if (friend != null) {
                System.out.println(friend.userId + " - " + friend.name);
            }

            temp = temp.next;
        }
    }

    // Find mutual friends
    static void mutualFriends(int id1, int id2) {
        User u1 = findUser(id1);
        User u2 = findUser(id2);

        if (u1 == null || u2 == null) {
            System.out.println("User not found");
            return;
        }

        Friend f1 = u1.friends;
        boolean found = false;

        System.out.println("Mutual Friends:");

        while (f1 != null) {
            if (hasFriend(u2, f1.friendId)) {
                User friend = findUser(f1.friendId);
                if (friend != null) {
                    System.out.println(friend.name);
                    found = true;
                }
            }
            f1 = f1.next;
        }

        if (!found) {
            System.out.println("No mutual friends");
        }
    }

    // Search user by name
    static void searchByName(String name) {
        User temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.name.equalsIgnoreCase(name)) {
                System.out.println("User Found: " + temp.userId
                        + " - " + temp.name);
                found = true;
            }
            temp = temp.next;
        }

        if (!found) System.out.println("User not found");
    }

    // Search user by ID
    static void searchById(int id) {
        User user = findUser(id);

        if (user != null) {
            System.out.println("User Found: " + user.name);
        } else {
            System.out.println("User not found");
        }
    }

    // Count friends of each user
    static void countFriends() {
        User temp = head;

        while (temp != null) {
            int count = 0;
            Friend f = temp.friends;

            while (f != null) {
                count++;
                f = f.next;
            }

            System.out.println(temp.name + " has " + count + " friends");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        addUser(1, "Aman", 20);
        addUser(2, "Riya", 21);
        addUser(3, "Rahul", 22);
        addUser(4, "Priya", 20);

        addFriend(1, 2);
        addFriend(1, 3);
        addFriend(2, 3);
        addFriend(2, 4);

        System.out.println();
        displayFriends(1);

        System.out.println();
        mutualFriends(1, 2);

        System.out.println();
        searchByName("Riya");
        searchById(3);

        System.out.println();
        countFriends();

        System.out.println();
        removeFriend(1, 3);

        System.out.println();
        displayFriends(1);
    }
}
