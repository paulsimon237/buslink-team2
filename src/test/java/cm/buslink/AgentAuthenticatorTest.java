package cm.buslink;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
class AgentAuthenticatorTest {

    @Test
    void loginSucceedsWithCorrectCredentials() {
        AgentAuthenticator auth = new AgentAuthenticator();
        auth.register(new Agent("igor", "1234", true));
        assertTrue(auth.authenticate("igor", "1234"));
    }
    @Test
    void loginFailsWithWrongPassword() {
        AgentAuthenticator auth = new AgentAuthenticator();
        auth.register(new Agent("igor", "1234", true));
        assertFalse(auth.authenticate("igor", "wrongpassword"));
    }
    @Test
    void loginFailsWithInactiveAgent() {
        AgentAuthenticator auth = new AgentAuthenticator();
        auth.register(new Agent("paul", "abcd", false));
        assertFalse(auth.authenticate("paul", "abcd"));
    }
}