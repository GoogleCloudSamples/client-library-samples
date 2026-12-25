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

package com.google.cloud.file.v1beta1;

// [START file_v1beta1_cloudfilestoremanager_promote_replica]
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1beta1.Instance;
import com.google.cloud.filestore.v1beta1.InstanceName;
import com.google.cloud.filestore.v1beta1.PromoteReplicaRequest;
import java.util.concurrent.TimeUnit;

public class PromoteReplica {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    promoteReplica(projectId, locationId, instanceId);
  }

  /** Promotes a Filestore standby replica instance to an active primary instance. */
  public static void promoteReplica(String projectId, String locationId, String instanceId)
      throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();

      PromoteReplicaRequest request =
          PromoteReplicaRequest.newBuilder()
              .setName(name)
              .build();

      // PromoteReplica is a long-running operation; wait for it to complete.
      Instance response = client.promoteReplicaAsync(request).get(10, TimeUnit.MINUTES);

      System.out.println("Promoted replica instance: " + response.getName());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_promote_replica]