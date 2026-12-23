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

// [START ces_v1beta_agentservice_example_create]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.CreateExampleRequest;
import com.google.cloud.ces.v1beta.Example;
import java.io.IOException;

public class CreateExample {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us";
    String appId = "example-app-id";
    String exampleId = "example-example-id";
    createExample(projectId, locationId, appId, exampleId);
  }

  /**
   * Creates an example in a CES app.
   *
   * @param projectId the Google Cloud project ID
   * @param locationId the location ID of the app
   * @param appId the CES app ID
   * @param exampleId the optional example ID
   */
  public static void createExample(
      String projectId, String locationId, String appId, String exampleId) throws IOException {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);
      Example example = Example.newBuilder().setDisplayName("example-display-name").build();

      CreateExampleRequest.Builder requestBuilder =
          CreateExampleRequest.newBuilder().setParent(parent).setExample(example);
      if (exampleId != null && !exampleId.isEmpty()) {
        requestBuilder.setExampleId(exampleId);
      }
      CreateExampleRequest request = requestBuilder.build();

      Example response = client.createExample(request);
      System.out.println("Create Time: " + (response.hasCreateTime() ? response.getCreateTime().getSeconds() : "N/A"));
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Example Name: " + response.getName());
    }
  }
}
// [END ces_v1beta_agentservice_example_create]