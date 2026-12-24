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

package com.google.cloud.netapp.v1;

// [START netapp_v1_netapp_execute_ontap_delete]
import com.google.cloud.netapp.v1.ExecuteOntapDeleteRequest;
import com.google.cloud.netapp.v1.ExecuteOntapDeleteResponse;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.NetAppSettings;
import java.io.IOException;

public class ExecuteOntapDelete {

  public static void main(String[] args) throws IOException {
    String storagePoolId = "example-storage-pool-id";
    String ontapResourcePath = "api/storage/volumes/example-volume-id";
    String locationId = "example-location-id";
    String projectNumber = "123456789012";
    executeOntapDelete(storagePoolId, ontapResourcePath, locationId, projectNumber);
  }

  public static void executeOntapDelete(
      String storagePoolId, String ontapResourcePath, String locationId, String projectNumber)
      throws IOException {
    // Strip leading slashes to prevent invalid double-slash path segments in the resource URI.
    String sanitizedOntapResourcePath = ontapResourcePath.replaceAll("^/+", "");
    String ontapPath =
        String.format(
            "projects/%s/locations/%s/storagePools/%s/ontap/%s",
            projectNumber, locationId, storagePoolId, sanitizedOntapResourcePath);

    // Initialize client using Application Default Credentials (ADC) with HTTP/JSON transport.
    NetAppSettings settings = NetAppSettings.newHttpJsonBuilder().build();
    try (NetAppClient client = NetAppClient.create(settings)) {
      ExecuteOntapDeleteRequest request =
          ExecuteOntapDeleteRequest.newBuilder()
              .setOntapPath(ontapPath)
              .build();

      ExecuteOntapDeleteResponse response = client.executeOntapDelete(request);
      System.out.println("ONTAP delete executed successfully: " + response);
    }
  }
}
// [END netapp_v1_netapp_execute_ontap_delete]