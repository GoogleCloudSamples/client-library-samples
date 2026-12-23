// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.oslogin.v1;

// [START oslogin_v1_osloginservice_sshpublickey_create]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.cloud.oslogin.common.OsLoginProto.SshPublicKey;
import com.google.cloud.oslogin.v1.OsLoginServiceClient;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.util.Base64;

public class CreateSshPublicKey {

  public static void main(String[] args) throws IOException {
    String userId = "example-user@example.com";
    createSshPublicKey(userId);
  }

  public static void createSshPublicKey(String userId) throws IOException {
    try (OsLoginServiceClient client = OsLoginServiceClient.create()) {
      String parent = "users/" + userId;
      SshPublicKey sshPublicKey =
          SshPublicKey.newBuilder()
              .setKey(generateSshPublicKey())
              .build();

      SshPublicKey response = client.createSshPublicKey(parent, sshPublicKey);
      System.out.println("Created SSH public key with fingerprint: " + response.getFingerprint());
    } catch (FailedPreconditionException e) {
      System.err.println(
          "Error: Verify that the SSH public key is unique and valid for the user: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateSshPublicKey request failed for user " + userId + ": " + e.getMessage());
    }
  }

  private static String generateSshPublicKey() {
    try {
      KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
      generator.initialize(2048);
      KeyPair keyPair = generator.generateKeyPair();
      RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();

      ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
      try (DataOutputStream dataStream = new DataOutputStream(byteStream)) {
        byte[] keyType = "ssh-rsa".getBytes(StandardCharsets.UTF_8);
        dataStream.writeInt(keyType.length);
        dataStream.write(keyType);

        byte[] exponent = publicKey.getPublicExponent().toByteArray();
        dataStream.writeInt(exponent.length);
        dataStream.write(exponent);

        byte[] modulus = publicKey.getModulus().toByteArray();
        dataStream.writeInt(modulus.length);
        dataStream.write(modulus);
      }

      String encodedKey = Base64.getEncoder().encodeToString(byteStream.toByteArray());
      return "ssh-rsa " + encodedKey + " example-user@example.com";
    } catch (NoSuchAlgorithmException | IOException e) {
      throw new IllegalStateException("Failed to generate SSH key pair", e);
    }
  }
}
// [END oslogin_v1_osloginservice_sshpublickey_create]