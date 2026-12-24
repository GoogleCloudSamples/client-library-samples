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

package com.google.cloud.ces.v1beta;

// [START ces_v1beta_agentservice_example_get]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.cloud.ces.v1beta.Example;
import com.google.cloud.ces.v1beta.GetExampleRequest;

public class GetExample {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String exampleId = "example-example_id";
    getExample(projectId, locationId, appId, exampleId);
  }

  public static void getExample(
      String projectId, String locationId, String appId, String exampleId) throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/examples/%s",
              projectId, locationId, appId, exampleId);

      GetExampleRequest request = GetExampleRequest.newBuilder().setName(name).build();
      Example response = client.getExample(request);

      System.out.println("Retrieved example: " + response.getName());
    }
  }
}
// [END ces_v1beta_agentservice_example_get]