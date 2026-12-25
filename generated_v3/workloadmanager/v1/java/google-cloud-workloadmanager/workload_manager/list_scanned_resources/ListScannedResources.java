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

package com.google.cloud.workloadmanager.v1;

// [START workloadmanager_v1_workloadmanager_scannedresources_list]
import com.google.cloud.workloadmanager.v1.ListScannedResourcesRequest;
import com.google.cloud.workloadmanager.v1.ScannedResource;
import com.google.cloud.workloadmanager.v1.WorkloadManagerClient;

public class ListScannedResources {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String evaluationId = "example-evaluation-id";
    String executionId = "example-execution-id";
    listScannedResources(projectId, locationId, evaluationId, executionId);
  }

  public static void listScannedResources(
      String projectId, String locationId, String evaluationId, String executionId)
      throws Exception {
    // Initialize client that will be used to send requests.
    try (WorkloadManagerClient client = WorkloadManagerClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/evaluations/%s/executions/%s",
              projectId, locationId, evaluationId, executionId);

      ListScannedResourcesRequest request =
          ListScannedResourcesRequest.newBuilder().setParent(parent).build();

      int count = 0;
      for (ScannedResource resource : client.listScannedResources(request).iterateAll()) {
        System.out.println(
            "Scanned resource: " + resource.getResource() + " (type: " + resource.getType() + ")");
        count++;
      }
      System.out.println("Total scanned resources for " + executionId + ": " + count);
    }
  }
}
// [END workloadmanager_v1_workloadmanager_scannedresources_list]