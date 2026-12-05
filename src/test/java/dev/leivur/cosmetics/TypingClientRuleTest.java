package dev.leivur.cosmetics;

import dev.leivur.cosmetics.typing.client.TypingClient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TypingClientRuleTest {
    @Test
    void rule() {
        assertFalse(TypingClient.isTyping(null));
        assertFalse(TypingClient.isTyping(""));
        assertFalse(TypingClient.isTyping("   "));
        assertFalse(TypingClient.isTyping("/gamemode creative"));
        assertTrue(TypingClient.isTyping("hola"));
    }
}
