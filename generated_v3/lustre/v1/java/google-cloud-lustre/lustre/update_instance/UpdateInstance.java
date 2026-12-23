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

package com.google.cloud.lustre.v1;

// [START lustre_v1_lustre_instance_update]
import com.google.cloud.lustre.v1.Instance;
import com.google.cloud.lustre.v1.LustreClient;
import com.google.cloud.lustre.v1.LustreSettings;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdateInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    updateInstance(projectId, locationId, instanceId);
  }

  /** Updates the description of an existing Managed Lustre instance. */
  public static void updateInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    LustreSettings settings = LustreSettings.newHttpJsonBuilder().build();
    try (LustreClient client = LustreClient.create(settings)) {
      Instance instance =
          Instance.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId))
              .setDescription("Updated Managed Lustre instance description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Wait for the long-running operation to complete.
      Instance response =
          client.updateInstanceAsync(instance, updateMask).get(10, TimeUnit.MINUTES);
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Creation Date: " + response.getCreateTime().getSeconds());
      System.out.println("Capacity GiB: " + response.getCapacityGib());
      System.out.println("Description: " + response.getDescription());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END lustre_v1_lustre_instance_update]