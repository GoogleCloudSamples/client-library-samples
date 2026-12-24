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

package com.google.cloud.filestore.v1beta1;

// [START file_v1beta1_cloudfilestoremanager_instance_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1beta1.Instance;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    updateInstance(projectId, locationId, instanceId);
  }

  public static void updateInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      String instanceName =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);
      Instance instance =
          Instance.newBuilder()
              .setName(instanceName)
              .setDescription("Updated Filestore instance description")
              .build();

      // UpdateInstance is a long-running operation; wait for it to complete.
      Instance response = client.updateInstanceAsync(instance, updateMask).get();
      System.out.println("Updated instance: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateInstance request failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_instance_update]