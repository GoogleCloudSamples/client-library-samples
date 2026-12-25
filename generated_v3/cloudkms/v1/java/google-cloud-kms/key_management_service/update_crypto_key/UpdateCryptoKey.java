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

// [START cloudkms_v1_keymanagementservice_cryptokey_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.kms.v1.CryptoKey;
import com.google.cloud.kms.v1.CryptoKeyName;
import com.google.cloud.kms.v1.KeyManagementServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateCryptoKey {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String keyRingId = "example-key_ring_id";
    String cryptoKeyId = "example-crypto_key_id";
    updateCryptoKey(projectId, locationId, keyRingId, cryptoKeyId);
  }

  public static void updateCryptoKey(
      String projectId, String locationId, String keyRingId, String cryptoKeyId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (KeyManagementServiceClient client = KeyManagementServiceClient.create()) {
      CryptoKey cryptoKey =
          CryptoKey.newBuilder()
              .setName(CryptoKeyName.format(projectId, locationId, keyRingId, cryptoKeyId))
              .putLabels("env", "test")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      CryptoKey updatedCryptoKey = client.updateCryptoKey(cryptoKey, updateMask);
      System.out.println("Updated crypto key: " + updatedCryptoKey.getName());
      System.out.println("Labels: " + updatedCryptoKey.getLabelsMap());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateCryptoKey request failed for crypto key "
              + cryptoKeyId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudkms_v1_keymanagementservice_cryptokey_update]