package matchmaking;

import gameplatform.profile_and_authentication.UserProfile;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class MatchQueueTest {

    @Test
    void enqueue_addsUserAndReturnTrue(){
        UserProfile user = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();
        assertTrue(queue.enqueue(user));

        List<UserProfile> players = queue.snapshot();
        assertEquals(1, players.size());
    }

    @Test
    void enqueue_addSameUserTwiceAndReturnFalse(){
        UserProfile user = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();
        queue.enqueue(user);

        assertFalse(queue.enqueue(user));

        List<UserProfile> players = queue.snapshot();
        assertEquals(1, players.size());
    }

    @Test
    void snapshot_returnQueueInOrder(){
        UserProfile user1 = mock(UserProfile.class);
        UserProfile user2 = mock(UserProfile.class);
        UserProfile user3 = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();
        queue.enqueue(user1);
        queue.enqueue(user2);
        queue.enqueue(user3);

        assertEquals(List.of(user1, user2, user3), queue.snapshot());
    }

    @Test
    void snapshot_isIndependentCopy(){
        UserProfile user1 = mock(UserProfile.class);
        UserProfile user2 = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();
        queue.enqueue(user1);

        List<UserProfile> players = queue.snapshot();

        queue.enqueue(user2);

        List<UserProfile> players2 = queue.snapshot();

        assertNotEquals(players, players2);
    }

    @Test
    void remove_existingUser_ReturnTrue(){
        UserProfile user1 = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();
        queue.enqueue(user1);

        assertTrue(queue.remove(user1));
    }

    @Test
    void remove_nonExistingUser_ReturnFalse(){
        MatchQueue queue = new MatchQueue();
        assertFalse(queue.remove(mock(UserProfile.class)));
    }

    @Test
    void removeMatchedUsers_allPresent_RemovesAndReturnsTrue(){
        UserProfile user1 = mock(UserProfile.class);
        UserProfile user2 = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();
        queue.enqueue(user1);
        queue.enqueue(user2);

        assertTrue(queue.removeMatchedUsers(List.of(user1, user2)));
    }

    @Test
    void removeMatchedUsers_anyMissing_doesNothingAndReturnsFalse(){
        UserProfile user1 = mock(UserProfile.class);
        UserProfile user2 = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();
        queue.enqueue(user1);
        queue.enqueue(user2);

        assertFalse(queue.removeMatchedUsers(List.of(user1, mock(UserProfile.class))));
    }

    @Test
    void enqueue_notifiesListeners(){
        UserProfile user1 = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();

        QueueSizeListener listener = mock(QueueSizeListener.class);

        queue.addListener(listener);

        queue.enqueue(user1);

        verify(listener).onQueueSizeChanged(1);
        verifyNoMoreInteractions(listener);
    }

    @Test
    void remove_notifiesListeners(){
        UserProfile user1 = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();

        QueueSizeListener listener = mock(QueueSizeListener.class);

        queue.addListener(listener);

        queue.enqueue(user1);

        queue.remove(user1);

        verify(listener).onQueueSizeChanged(1);
        verify(listener).onQueueSizeChanged(0);
        verifyNoMoreInteractions(listener);
    }

    @Test
    void removeMatchedUsers_notifiesListeners(){
        UserProfile user1 = mock(UserProfile.class);
        UserProfile user2 = mock(UserProfile.class);

        MatchQueue queue = new MatchQueue();

        QueueSizeListener listener = mock(QueueSizeListener.class);

        queue.addListener(listener);

        queue.enqueue(user1);
        queue.enqueue(user2);

        queue.removeMatchedUsers(List.of(user1, user2));

        verify(listener).onQueueSizeChanged(1);
        verify(listener).onQueueSizeChanged(2);
        verify(listener).onQueueSizeChanged(0);
        verifyNoMoreInteractions(listener);
    }
}
