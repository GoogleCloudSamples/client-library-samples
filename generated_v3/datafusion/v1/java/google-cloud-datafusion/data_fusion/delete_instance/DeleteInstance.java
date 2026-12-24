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

package com.google.cloud.datafusion.v1;

// [START datafusion_v1_datafusion_instance_delete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.datafusion.v1.DataFusionClient;
import com.google.cloud.datafusion.v1.InstanceName;
import com.google.cloud.datafusion.v1.OperationMetadata;
import com.google.protobuf.Empty;

public class DeleteInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    deleteInstance(projectId, locationId, instanceId);
  }

  // Deletes a Cloud Data Fusion instance and prints the operation name.
  public static void deleteInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (DataFusionClient client = DataFusionClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();

      OperationFuture<Empty, OperationMetadata> operation = client.deleteInstanceAsync(name);
      String operationName = operation.getName();
      System.out.printf("Deleted instance: %s (operation: %s)%n", name, operationName);
    }
  }
}
// [END datafusion_v1_datafusion_instance_delete]