package model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Pass {
	    public static String hash(String id, String pass) {
	        try {
	            MessageDigest md = MessageDigest.getInstance("SHA-256");
	            byte[] bytes = md.digest((id + ":" + pass).getBytes(StandardCharsets.UTF_8));
	            return HexFormat.of().formatHex(bytes);
	        } catch (NoSuchAlgorithmException e) {
	            throw new IllegalStateException("SHA-256が使えません", e);
	        }
	}
}
