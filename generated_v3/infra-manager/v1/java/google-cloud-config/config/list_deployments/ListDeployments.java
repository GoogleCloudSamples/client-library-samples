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

// [START infra-manager_v1_config_deployments_list]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.Deployment;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ListDeployments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listDeployments(projectId, locationId);
  }

  public static void listDeployments(String projectId, String locationId) throws Exception {
    try (ConfigClient client = ConfigClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (Deployment deployment : client.listDeployments(parent).iterateAll()) {
        System.out.println("Deployment: " + deployment.getName());
        System.out.println("Create Time: " + deployment.getCreateTime().getSeconds());
        System.out.println("Service Account: " + deployment.getServiceAccount());
      }
    }
  }
}
// [END infra-manager_v1_config_deployments_list]