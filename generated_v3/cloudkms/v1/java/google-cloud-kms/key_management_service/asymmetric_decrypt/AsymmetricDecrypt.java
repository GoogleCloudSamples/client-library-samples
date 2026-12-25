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

package com.google.cloud.cloudkms.v1;

// [START cloudkms_v1_keymanagementservice_asymmetric_decrypt]
import com.google.cloud.kms.v1.AsymmetricDecryptRequest;
import com.google.cloud.kms.v1.AsymmetricDecryptResponse;
import com.google.cloud.kms.v1.CryptoKeyVersionName;
import com.google.cloud.kms.v1.KeyManagementServiceClient;
import com.google.protobuf.ByteString;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class AsymmetricDecrypt {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String keyRingId = "example-key-ring-id";
    String cryptoKeyId = "example-crypto-key-id";
    String cryptoKeyVersionId = "example-crypto-key-version-id";
    byte[] ciphertext = "example-ciphertext".getBytes(StandardCharsets.UTF_8);

    asymmetricDecrypt(
        projectId, locationId, keyRingId, cryptoKeyId, cryptoKeyVersionId, ciphertext);
  }

  // Decrypts data that was encrypted using an asymmetric key pair.
  public static void asymmetricDecrypt(
      String projectId,
      String locationId,
      String keyRingId,
      String cryptoKeyId,
      String cryptoKeyVersionId,
      byte[] ciphertext)
      throws IOException {
    // Initialize client that will be used to send requests.
    try (KeyManagementServiceClient client = KeyManagementServiceClient.create()) {
      String name =
          CryptoKeyVersionName.format(
              projectId, locationId, keyRingId, cryptoKeyId, cryptoKeyVersionId);

      AsymmetricDecryptRequest request =
          AsymmetricDecryptRequest.newBuilder()
              .setName(name)
              .setCiphertext(ByteString.copyFrom(ciphertext))
              .build();

      AsymmetricDecryptResponse response = client.asymmetricDecrypt(request);

      System.out.printf("Decrypted plaintext: %s%n", response.getPlaintext().toStringUtf8());
    }
  }

  // Overload to support callers passing ciphertext as a String.
  public static void asymmetricDecrypt(
      String projectId,
      String locationId,
      String keyRingId,
      String cryptoKeyId,
      String cryptoKeyVersionId,
      String ciphertext)
      throws IOException {
    asymmetricDecrypt(
        projectId,
        locationId,
        keyRingId,
        cryptoKeyId,
        cryptoKeyVersionId,
        ciphertext.getBytes(StandardCharsets.UTF_8));
  }
}
// [END cloudkms_v1_keymanagementservice_asymmetric_decrypt]