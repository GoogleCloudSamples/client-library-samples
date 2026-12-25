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

// [START cloudkms_v1_keymanagementservice_keyrings_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.kms.v1.KeyManagementServiceClient;
import com.google.cloud.kms.v1.KeyRing;
import com.google.cloud.kms.v1.LocationName;
import java.io.IOException;

public class ListKeyRings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listKeyRings(projectId, locationId);
  }

  public static void listKeyRings(String projectId, String locationId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (KeyManagementServiceClient client = KeyManagementServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      // List all key rings in the specified location.
      for (KeyRing keyRing : client.listKeyRings(parent).iterateAll()) {
        System.out.println(keyRing.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListKeyRings request failed for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END cloudkms_v1_keymanagementservice_keyrings_list]