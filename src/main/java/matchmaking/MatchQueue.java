package matchmaking;

import gameplatform.profile_and_authentication.UserProfile;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

/*
 * Matchmaking queue for UserProfiles objects.
 * Tracks which users are actively queued
 * Updates listeners on any size changes
 */
public class MatchQueue {
    private final Deque<UserProfile> queue = new ArrayDeque<>();
    private final Set<UserProfile> inQueue = new HashSet<UserProfile>();
    private final ReentrantLock lock = new ReentrantLock();

    // Listeners that are notified whenever the size of queue changes
    private final List<QueueSizeListener> listeners = new ArrayList<>();

    // Register listeners
    public void addListener(QueueSizeListener l) {
        listeners.add(l);
    }

    // Notifies all registered listeners of the current queue size
    private void notifySizeChange(){
        int size;
        lock.lock();
        try {
            size = queue.size();
        }finally {
            lock.unlock();
        }

        for(QueueSizeListener l : listeners){
            try{
                l.onQueueSizeChanged(size);
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }
    }

    // Add user to queue
    public boolean enqueue(UserProfile u){
        lock.lock();
        try{
            if(inQueue.add(u)){
                queue.addLast(u);
            }else{
                return false;   // User is already queued
            }
        } finally {
            lock.unlock();
        }
        notifySizeChange();
        return true;
    }

    /*
     * Removes a single user from the queue
     */
    public boolean remove(UserProfile u){
        boolean removed;
        lock.lock();
        try{
            removed = queue.remove(u) && inQueue.remove(u);
        } finally {
            lock.unlock();
        }

        if(removed){
            notifySizeChange();
        }
        return removed;
    }

    /*
     * Removed matched users from the queue.
     * If any of the matched users are not in the queue, nothing is removed.
     */
    public boolean removeMatchedUsers(Collection<UserProfile> users){
        Objects.requireNonNull(users);
        lock.lock();
        try{
            if(!inQueue.containsAll(users)) return false;
            for(UserProfile u : users){
                inQueue.remove(u);
                queue.remove(u);
            }
        }finally {
            lock.unlock();
        }

        notifySizeChange();
        return true;
    }

    // Return immutable snapshot of the current queue
    public List<UserProfile> snapshot(){
        lock.lock();
        try {
            return List.copyOf(queue);
        }finally {
            lock.unlock();
        }
    }
}
