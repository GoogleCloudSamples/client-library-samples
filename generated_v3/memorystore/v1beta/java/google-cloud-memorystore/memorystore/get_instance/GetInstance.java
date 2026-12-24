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

package com.google.cloud.memorystore.v1beta;

// [START memorystore_v1beta_memorystore_instance_get]
import com.google.cloud.memorystore.v1beta.Instance;
import com.google.cloud.memorystore.v1beta.InstanceName;
import com.google.cloud.memorystore.v1beta.MemorystoreClient;
import java.io.IOException;

public class GetInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    getInstance(projectId, locationId, instanceId);
  }

  public static void getInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();

      Instance instance = client.getInstance(name);
      System.out.println("Retrieved instance: " + instance.getName());
      System.out.println("State: " + instance.getState());
    }
  }
}
// [END memorystore_v1beta_memorystore_instance_get]