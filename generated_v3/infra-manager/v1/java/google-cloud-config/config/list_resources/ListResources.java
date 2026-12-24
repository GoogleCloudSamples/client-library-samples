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

package com.google.cloud.config.v1;

// [START infra-manager_v1_config_resources_list]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.ListResourcesRequest;
import com.google.cloud.config.v1.Resource;
import java.io.IOException;

public class ListResources {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String deploymentId = "example-deployment-id";
    String revisionId = "example-revision-id";
    listResources(projectId, locationId, deploymentId, revisionId);
  }

  public static void listResources(
      String projectId, String locationId, String deploymentId, String revisionId)
      throws Exception {
    // Initialize client that will be closed when the block terminates.
    try (ConfigClient client = ConfigClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/deployments/%s/revisions/%s",
              projectId, locationId, deploymentId, revisionId);

      ListResourcesRequest request = ListResourcesRequest.newBuilder().setParent(parent).build();

      // List all resources associated with the specified revision.
      for (Resource resource : client.listResources(request).iterateAll()) {
        System.out.println("Resource: " + resource.getName());
        System.out.println("State: " + resource.getState());
      }
    }
  }
}
// [END infra-manager_v1_config_resources_list]