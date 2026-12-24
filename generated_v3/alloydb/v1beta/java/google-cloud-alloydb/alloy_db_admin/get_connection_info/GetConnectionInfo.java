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

package com.google.cloud.alloydb.v1beta;

// [START alloydb_v1beta_alloydbadmin_connectioninfo_get]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.ConnectionInfo;
import com.google.cloud.alloydb.v1beta.GetConnectionInfoRequest;
import java.io.IOException;

public class GetConnectionInfo {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String instanceId = "example-instance_id";
    getConnectionInfo(projectId, locationId, clusterId, instanceId);
  }

  public static void getConnectionInfo(
      String projectId, String locationId, String clusterId, String instanceId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/clusters/%s/instances/%s",
              projectId, locationId, clusterId, instanceId);

      GetConnectionInfoRequest request =
          GetConnectionInfoRequest.newBuilder().setParent(parent).build();

      ConnectionInfo response = client.getConnectionInfo(request);
      System.out.println("IP Address: " + response.getIpAddress());
      System.out.println("Instance UID: " + response.getInstanceUid());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_connectioninfo_get]