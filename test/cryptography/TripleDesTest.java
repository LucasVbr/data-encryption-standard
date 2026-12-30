package cryptography;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TripleDesTest {

    private final ArrayList<TripleDes> FIXTURE = new ArrayList<>();

    @BeforeEach
    public void init() {
        int[][][] MASTER_KEYS =
                {{{
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                }, {
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                }, {
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                }}, {{
                        1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0,
                        0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0,
                        0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0,
                        0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1,
                }, {
                        1, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1,
                        1, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1,
                        1, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1,
                        1, 0, 1, 0, 1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1,
                }, {
                        1, 1, 0, 1, 1, 1, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1,
                        0, 0, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1,
                        1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 0, 0,
                        0, 0, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1,
                }}
                };

        for (int[][] masterKeys : MASTER_KEYS) FIXTURE.add(new TripleDes(masterKeys));
    }

    @Test
    @DisplayName("crypte() & decrypte()")
    void crypteDecrypte() {
        for (TripleDes tripleDes : FIXTURE) {
            String message = "Hello World!";
            int[] messageCrypte = tripleDes.crypte(message);
            assertEquals(message, tripleDes.decrypte(messageCrypte));
        }
    }

    @Test
    @DisplayName("decrypte() retrouve le message quelles que soient les clés")
    void crypteDecrypteClesAleatoires() {
        String message = "Bonjour tout le monde, ceci est un message.";
        for (int i = 0; i < 500; i++) {
            TripleDes chiffre = new TripleDes();
            assertEquals(message, chiffre.decrypte(chiffre.crypte(message)));
        }
    }

    @Test
    @DisplayName("un second message n'empêche pas de décrypter le premier")
    void crypterPlusieursMessages() {
        TripleDes chiffre = new TripleDes();
        int[] premier = chiffre.crypte("Premier message");
        int[] second = chiffre.crypte("Second");
        assertEquals("Premier message", chiffre.decrypte(premier));
        assertEquals("Second", chiffre.decrypte(second));
    }

    @Test
    @DisplayName("tous les caractères sont acceptés")
    void crypteDecrypteCaracteresSpeciaux() {
        for (String message : new String[]{"", "éàç", "10 €", "ā", "日本語", "🔐", "12345678"}) {
            TripleDes chiffre = new TripleDes();
            assertEquals(message, chiffre.decrypte(chiffre.crypte(message)));
        }
    }
}
