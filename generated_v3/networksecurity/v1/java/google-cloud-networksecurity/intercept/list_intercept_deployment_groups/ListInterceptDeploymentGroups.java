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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_intercept_interceptdeploymentgroups_list]
import com.google.cloud.networksecurity.v1.InterceptClient;
import com.google.cloud.networksecurity.v1.InterceptDeploymentGroup;
import java.io.IOException;

public class ListInterceptDeploymentGroups {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // Intercept deployment group resources are typically global.
    String locationId = "global";
    listInterceptDeploymentGroups(projectId, locationId);
  }

  public static void listInterceptDeploymentGroups(String projectId, String locationId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (InterceptClient client = InterceptClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (InterceptDeploymentGroup deploymentGroup :
          client.listInterceptDeploymentGroups(parent).iterateAll()) {
        System.out.println("Intercept Deployment Group: " + deploymentGroup.getName());
      }
    }
  }
}
// [END networksecurity_v1_intercept_interceptdeploymentgroups_list]