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

// [START cloudkms_v1_keymanagementservice_generate_random_bytes]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.kms.v1.GenerateRandomBytesResponse;
import com.google.cloud.kms.v1.KeyManagementServiceClient;
import com.google.cloud.kms.v1.LocationName;
import com.google.cloud.kms.v1.ProtectionLevel;
import java.io.IOException;

public class GenerateRandomBytes {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    int lengthBytes = 32;
    generateRandomBytes(projectId, locationId, lengthBytes);
  }

  public static void generateRandomBytes(String projectId, String locationId, int lengthBytes)
      throws IOException {
    try (KeyManagementServiceClient client = KeyManagementServiceClient.create()) {
      ProtectionLevel protectionLevel = ProtectionLevel.HSM;
      LocationName locationName = LocationName.of(projectId, locationId);

      GenerateRandomBytesResponse response =
          client.generateRandomBytes(locationName.toString(), lengthBytes, protectionLevel);

      System.out.println(
          "Random bytes generated successfully. Byte count: " + response.getData().size());
    } catch (ApiException e) {
      System.err.println(
          "Error: GenerateRandomBytes request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }

  public static void generateRandomBytes(String projectId, String locationId, String lengthBytes)
      throws IOException {
    generateRandomBytes(projectId, locationId, Integer.parseInt(lengthBytes));
  }
}
// [END cloudkms_v1_keymanagementservice_generate_random_bytes]