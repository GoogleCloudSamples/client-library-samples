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

// [START infra-manager_v1_config_deployment_create]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.Deployment;
import com.google.cloud.config.v1.TerraformBlueprint;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String deploymentId = "example-deployment-id";
    String serviceAccountId = "example-service-account-id";

    createDeployment(projectId, locationId, deploymentId, serviceAccountId);
  }

  public static void createDeployment(
      String projectId, String locationId, String deploymentId, String serviceAccountId)
      throws Exception {
    try (ConfigClient client = ConfigClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String serviceAccount =
          String.format("projects/%s/serviceAccounts/%s", projectId, serviceAccountId);

      String gcsSource = String.format("gs://%s-im-blueprint/blueprint.zip", projectId);
      TerraformBlueprint blueprint =
          TerraformBlueprint.newBuilder()
              .setGcsSource(gcsSource)
              .build();

      Deployment deployment =
          Deployment.newBuilder()
              .setServiceAccount(serviceAccount)
              .setTerraformBlueprint(blueprint)
              .build();

      // Initiate the long-running operation and wait for completion.
      Deployment response =
          client.createDeploymentAsync(parent, deployment, deploymentId).get(1, TimeUnit.HOURS);

      System.out.println("Deployment created: " + response.getName());
      System.out.println("Deployment state: " + response.getState());
    }
  }
}
// [END infra-manager_v1_config_deployment_create]