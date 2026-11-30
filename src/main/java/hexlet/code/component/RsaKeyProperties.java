package hexlet.code.component;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.io.ResourceLoader;
import org.springframework.security.converter.RsaKeyConverters;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

@Component
@ConfigurationProperties(prefix = "rsa")
public class RsaKeyProperties {

    @Autowired
    private ResourceLoader resourceLoader;

    private String privateKey;
    private String publicKey;

    private RSAPrivateKey rsaPrivateKey;
    private RSAPublicKey rsaPublicKey;

    @PostConstruct
    void loadKeys() throws IOException {
        rsaPrivateKey = RsaKeyConverters.pkcs8()
                .convert(new ByteArrayInputStream(loadPemContent(privateKey).getBytes(StandardCharsets.UTF_8)));
        rsaPublicKey = RsaKeyConverters.x509()
                .convert(new ByteArrayInputStream(loadPemContent(publicKey).getBytes(StandardCharsets.UTF_8)));
    }

    private String loadPemContent(String value) throws IOException {
        if (value.startsWith("classpath:") || value.startsWith("file:")) {
            return resourceLoader.getResource(value).getContentAsString(StandardCharsets.UTF_8);
        }
        return value.replace("\\n", "\n");
    }

    public void setPrivateKey(String privateKey) {
        this.privateKey = privateKey;
    }

    public void setPublicKey(String publicKey) {
        this.publicKey = publicKey;
    }

    public RSAPublicKey getPublicKey() {
        return rsaPublicKey;
    }

    public RSAPrivateKey getPrivateKey() {
        return rsaPrivateKey;
    }
}
