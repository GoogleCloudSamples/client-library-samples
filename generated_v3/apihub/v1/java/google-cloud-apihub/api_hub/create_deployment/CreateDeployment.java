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

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihub_deployment_create]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Attribute;
import com.google.cloud.apihub.v1.AttributeValues;
import com.google.cloud.apihub.v1.Deployment;

public class CreateDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String deploymentId = "example-deployment-id";
    createDeployment(projectId, locationId, deploymentId);
  }

  public static void createDeployment(String projectId, String locationId, String deploymentId)
      throws Exception {
    try (ApiHubClient client = ApiHubClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      Attribute deploymentTypeAttribute =
          client.getAttribute(
              String.format(
                  "projects/%s/locations/%s/attributes/system-deployment-type",
                  projectId,
                  locationId));
      Attribute.AllowedValue allowedValue = deploymentTypeAttribute.getAllowedValues(0);

      AttributeValues deploymentType =
          AttributeValues.newBuilder()
              .setEnumValues(
                  AttributeValues.EnumAttributeValues.newBuilder()
                      .addValues(allowedValue)
                      .build())
              .build();

      Deployment deployment =
          Deployment.newBuilder()
              .setDisplayName("Sample Deployment")
              .setDeploymentType(deploymentType)
              .setResourceUri("organizations/cymbal/environments/staging/apis/orders")
              .addEndpoints("https://api.example.com")
              .build();

      Deployment response = client.createDeployment(parent, deployment, deploymentId);
      System.out.println("Created deployment: " + response.getName());
    }
  }
}
// [END apihub_v1_apihub_deployment_create]