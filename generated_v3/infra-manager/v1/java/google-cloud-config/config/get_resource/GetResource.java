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

// [START infra-manager_v1_config_resource_get]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.Resource;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class GetResource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String deploymentId = "example-deployment_id";
    String revisionId = "example-revision_id";
    String resourceId = "example-resource_id";
    getResource(projectId, locationId, deploymentId, revisionId, resourceId);
  }

  public static void getResource(
      String projectId,
      String locationId,
      String deploymentId,
      String revisionId,
      String resourceId)
      throws Exception {
    try (ConfigClient client = ConfigClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/deployments/%s/revisions/%s/resources/%s",
              projectId, locationId, deploymentId, revisionId, resourceId);

      Resource resource = client.getResource(name);

      System.out.println("Resource name: " + resource.getName());
      System.out.println("Resource state: " + resource.getState());
    }
  }
}
// [END infra-manager_v1_config_resource_get]