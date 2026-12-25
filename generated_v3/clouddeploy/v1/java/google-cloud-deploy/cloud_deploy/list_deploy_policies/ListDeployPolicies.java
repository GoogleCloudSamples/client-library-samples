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

package com.google.cloud.deploy.v1;

// [START clouddeploy_v1_clouddeploy_deploypolicies_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.DeployPolicy;
import java.io.IOException;

public class ListDeployPolicies {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listDeployPolicies(projectId, locationId);
  }

  public static void listDeployPolicies(String projectId, String locationId) throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (DeployPolicy deployPolicy : client.listDeployPolicies(parent).iterateAll()) {
        System.out.println("Found deploy policy: " + deployPolicy.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListDeployPolicies request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_deploypolicies_list]