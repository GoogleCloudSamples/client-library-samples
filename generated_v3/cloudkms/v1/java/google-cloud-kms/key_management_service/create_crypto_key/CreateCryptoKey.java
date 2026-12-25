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

package com.google.cloud.kms.v1;

// [START cloudkms_v1_keymanagementservice_cryptokey_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.kms.v1.CryptoKey.CryptoKeyPurpose;
import com.google.cloud.kms.v1.CryptoKeyVersion.CryptoKeyVersionAlgorithm;
import java.io.IOException;

public class CreateCryptoKey {

  public static void main(String[] args) throws Exception {
    String cryptoKeyId = "example-crypto_key_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String keyRingId = "example-key_ring_id";
    createCryptoKey(cryptoKeyId, projectId, locationId, keyRingId);
  }

  public static void createCryptoKey(
      String cryptoKeyId, String projectId, String locationId, String keyRingId)
      throws Exception {
    // Initialize client that will be closed when the try-with-resources block exits.
    try (KeyManagementServiceClient client = KeyManagementServiceClient.create()) {
      String parent = KeyRingName.format(projectId, locationId, keyRingId);
      CryptoKey cryptoKey =
          CryptoKey.newBuilder()
              .setPurpose(CryptoKeyPurpose.ENCRYPT_DECRYPT)
              .setVersionTemplate(
                  CryptoKeyVersionTemplate.newBuilder()
                      .setAlgorithm(CryptoKeyVersionAlgorithm.GOOGLE_SYMMETRIC_ENCRYPTION)
                      .build())
              .build();

      CryptoKey createdKey = client.createCryptoKey(parent, cryptoKeyId, cryptoKey);
      System.out.println("Created CryptoKey: " + createdKey.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the key ID is unique or reuse the existing key: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateCryptoKey request failed for key "
              + cryptoKeyId
              + " in key ring "
              + keyRingId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudkms_v1_keymanagementservice_cryptokey_create]