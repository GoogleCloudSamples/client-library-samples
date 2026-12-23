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

package com.google.cloud.container.v1;

// [START container_v1_clustermanager_set_master_auth]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.MasterAuth;
import com.google.container.v1.Operation;
import com.google.container.v1.SetMasterAuthRequest;
import java.io.IOException;

public class SetMasterAuth {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    setMasterAuth(projectId, locationId, clusterId);
  }

  public static void setMasterAuth(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      SetMasterAuthRequest.Action action = SetMasterAuthRequest.Action.SET_USERNAME;
      MasterAuth update = MasterAuth.newBuilder().build();
      String name = String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      SetMasterAuthRequest request =
          SetMasterAuthRequest.newBuilder()
              .setName(name)
              .setAction(action)
              .setUpdate(update)
              .build();

      Operation response = client.setMasterAuth(request);
      System.out.println("Operation started: " + response.getName());
      System.out.println("Operation status: " + response.getStatus());
    }
  }
}
// [END container_v1_clustermanager_set_master_auth]