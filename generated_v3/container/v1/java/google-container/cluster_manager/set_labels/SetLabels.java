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

// [START container_v1_clustermanager_set_labels]
import com.google.cloud.container.v1.ClusterManagerClient;
import com.google.container.v1.Cluster;
import com.google.container.v1.Operation;
import com.google.container.v1.SetLabelsRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SetLabels {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    setLabels(projectId, locationId, clusterId);
  }

  public static void setLabels(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ClusterManagerClient client = ClusterManagerClient.create()) {
      String clusterName =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      // Retrieve the current cluster to obtain the label fingerprint for concurrency control.
      Cluster cluster = client.getCluster(clusterName);
      String labelFingerprint = cluster.getLabelFingerprint();

      // SetLabels performs a full replacement of existing cluster labels.
      Map<String, String> resourceLabels = new HashMap<>();
      resourceLabels.put("environment", "test");

      SetLabelsRequest request =
          SetLabelsRequest.newBuilder()
              .setName(clusterName)
              .setLabelFingerprint(labelFingerprint)
              .putAllResourceLabels(resourceLabels)
              .build();

      Operation operation = client.setLabels(request);
      System.out.println("Cluster label update operation initiated: " + operation.getName());
    }
  }
}
// [END container_v1_clustermanager_set_labels]