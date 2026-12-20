package app.screenkeeper

import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.BigInteger
import java.security.KeyPairGenerator
import java.security.interfaces.RSAPublicKey

class AdbSignTest {
    /** Opens the signature with plain RSA math: it must hold 00 01 FF.. 00, the SHA-1 DigestInfo, then the token, as adbd expects. */
    @Test fun signsTokenAsSha1Digest() {
        val keys = KeyPairGenerator.getInstance("RSA").apply { initialize(2048) }.generateKeyPair()
        val pub = keys.public as RSAPublicKey
        val token = ByteArray(20) { (it * 13).toByte() }
        val signature = AdbClient.signToken(keys.private, token)
        assertEquals(256, signature.size)

        val info = "3021300906052b0e03021a05000414" + token.joinToString("") { "%02x".format(it) }
        val expected = "0001" + "ff".repeat(256 - 3 - info.length / 2) + "00" + info
        val opened = BigInteger(1, signature).modPow(pub.publicExponent, pub.modulus)
        assertEquals(BigInteger(expected, 16), opened)
    }
}
