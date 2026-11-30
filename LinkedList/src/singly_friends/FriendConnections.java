package singly_friends;

/** Q7. Singly Linked List: Social Media Friend Connections */
public class FriendConnections {

    /** Node of the nested linked list holding friend IDs. */
    static class FriendNode {
        int friendId;
        FriendNode next;
        FriendNode(int id) { friendId = id; }
    }

    static class User {
        int id; String name; int age;
        FriendNode friends;          // head of the friend-ID list
        int friendCount;
        User next;
        User(int id, String name, int age) { this.id = id; this.name = name; this.age = age; }

        boolean hasFriend(int fid) {
            for (FriendNode f = friends; f != null; f = f.next) if (f.friendId == fid) return true;
            return false;
        }
        void addFriendId(int fid) {
            FriendNode n = new FriendNode(fid);
            n.next = friends;
            friends = n;
            friendCount++;
        }
        boolean removeFriendId(int fid) {
            if (friends == null) return false;
            if (friends.friendId == fid) { friends = friends.next; friendCount--; return true; }
            FriendNode cur = friends;
            while (cur.next != null && cur.next.friendId != fid) cur = cur.next;
            if (cur.next == null) return false;
            cur.next = cur.next.next;
            friendCount--;
            return true;
        }
    }

    static class Network {
        private User head;

        void addUser(int id, String name, int age) {
            User u = new User(id, name, age);
            if (head == null) { head = u; return; }
            User cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = u;
        }

        User findById(int id) {
            for (User u = head; u != null; u = u.next) if (u.id == id) return u;
            return null;
        }

        User findByName(String name) {
            for (User u = head; u != null; u = u.next) if (u.name.equalsIgnoreCase(name)) return u;
            return null;
        }

        boolean addConnection(int a, int b) {
            User ua = findById(a), ub = findById(b);
            if (ua == null || ub == null || a == b || ua.hasFriend(b)) return false;
            ua.addFriendId(b);
            ub.addFriendId(a);
            return true;
        }

        boolean removeConnection(int a, int b) {
            User ua = findById(a), ub = findById(b);
            if (ua == null || ub == null) return false;
            boolean r1 = ua.removeFriendId(b), r2 = ub.removeFriendId(a);
            return r1 && r2;
        }

        void mutualFriends(int a, int b) {
            User ua = findById(a), ub = findById(b);
            if (ua == null || ub == null) { System.out.println("  User not found"); return; }
            StringBuilder sb = new StringBuilder();
            for (FriendNode f = ua.friends; f != null; f = f.next)
                if (ub.hasFriend(f.friendId)) sb.append(findById(f.friendId).name).append(" ");
            System.out.println("  Mutual friends of " + ua.name + " & " + ub.name + ": "
                    + (sb.length() == 0 ? "none" : sb.toString().trim()));
        }

        void displayFriends(int id) {
            User u = findById(id);
            if (u == null) { System.out.println("  User not found"); return; }
            StringBuilder sb = new StringBuilder();
            for (FriendNode f = u.friends; f != null; f = f.next)
                sb.append(findById(f.friendId).name).append(" (ID ").append(f.friendId).append(")  ");
            System.out.println("  Friends of " + u.name + ": " + (sb.length() == 0 ? "none" : sb.toString().trim()));
        }

        void countFriends() {
            for (User u = head; u != null; u = u.next)
                System.out.println("  " + u.name + " (ID " + u.id + "): " + u.friendCount + " friend(s)");
        }
    }

    public static void main(String[] args) {
        Network net = new Network();
        net.addUser(1, "Vishnu", 19);
        net.addUser(2, "Rahul", 20);
        net.addUser(3, "Priya", 21);
        net.addUser(4, "Aman", 20);
        net.addUser(5, "Neha", 19);

        net.addConnection(1, 2); net.addConnection(1, 3);
        net.addConnection(2, 3); net.addConnection(2, 4);
        net.addConnection(4, 5);

        System.out.println("Friends of Vishnu:"); net.displayFriends(1);
        System.out.println("\nMutual friends:");  net.mutualFriends(1, 2);
        net.mutualFriends(1, 5);

        System.out.println("\nSearch by name 'Priya': " + net.findByName("Priya").id);
        System.out.println("Search by ID 4: " + net.findById(4).name);

        System.out.println("\nFriend counts:"); net.countFriends();

        System.out.println("\nRemove connection 1-3: " + net.removeConnection(1, 3));
        net.displayFriends(1); net.displayFriends(3);
        System.out.println("\nFriend counts:"); net.countFriends();
    }
}
