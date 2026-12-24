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

// [START netapp_v1_netapp_execute_ontap_patch]
import com.google.cloud.netapp.v1.ExecuteOntapPatchRequest;
import com.google.cloud.netapp.v1.ExecuteOntapPatchResponse;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.NetAppSettings;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;

public class ExecuteOntapPatch {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String storagePoolId = "example-storage_pool_id";
    String ontapResourcePath = "example-ontap_resource_path";
    String projectId = "example-project_id";
    executeOntapPatch(locationId, storagePoolId, ontapResourcePath, projectId);
  }

  /** Sends an ONTAP PATCH request to an ONTAP-mode storage pool resource. */
  public static void executeOntapPatch(
      String locationId, String storagePoolId, String ontapResourcePath, String projectId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create(NetAppSettings.newHttpJsonBuilder().build())) {
      Struct body =
          Struct.newBuilder()
              .putFields(
                  "comment", Value.newBuilder().setStringValue("example-comment").build())
              .build();
      String ontapPath =
          String.format(
              "projects/%s/locations/%s/storagePools/%s/ontap/%s",
              projectId, locationId, storagePoolId, ontapResourcePath);

      ExecuteOntapPatchRequest request =
          ExecuteOntapPatchRequest.newBuilder()
              .setOntapPath(ontapPath)
              .setBody(body)
              .build();

      ExecuteOntapPatchResponse response = client.executeOntapPatch(request);
      System.out.println("ONTAP PATCH executed successfully: " + response);
    }
  }
}
// [END netapp_v1_netapp_execute_ontap_patch]