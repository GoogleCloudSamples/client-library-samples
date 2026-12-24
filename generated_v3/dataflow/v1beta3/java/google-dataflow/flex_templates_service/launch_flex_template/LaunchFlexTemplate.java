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

package com.google.dataflow.v1beta3;

// [START dataflow_v1beta3_flextemplatesservice_launch_flex_template]
import com.google.api.gax.rpc.ApiException;
import com.google.dataflow.v1beta3.FlexTemplatesServiceClient;
import com.google.dataflow.v1beta3.LaunchFlexTemplateParameter;
import com.google.dataflow.v1beta3.LaunchFlexTemplateRequest;
import com.google.dataflow.v1beta3.LaunchFlexTemplateResponse;
import java.io.IOException;

public class LaunchFlexTemplate {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String containerSpecGcsUri = "gs://example-bucket/example-template.json";
    launchFlexTemplate(projectId, locationId, containerSpecGcsUri);
  }

  public static void launchFlexTemplate(
      String projectId, String locationId, String containerSpecGcsUri) throws IOException {
    try (FlexTemplatesServiceClient client = FlexTemplatesServiceClient.create()) {
      LaunchFlexTemplateParameter launchParameter =
          LaunchFlexTemplateParameter.newBuilder()
              .setJobName("example-flex-job-" + System.currentTimeMillis())
              .setContainerSpecGcsPath(containerSpecGcsUri)
              .build();

      LaunchFlexTemplateRequest request =
          LaunchFlexTemplateRequest.newBuilder()
              .setProjectId(projectId)
              .setLocation(locationId)
              .setLaunchParameter(launchParameter)
              .build();

      LaunchFlexTemplateResponse response = client.launchFlexTemplate(request);
      System.out.println("Launched Dataflow job ID: " + response.getJob().getId());
    } catch (ApiException e) {
      System.err.println(
          "Error: LaunchFlexTemplate request failed for template "
              + containerSpecGcsUri
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataflow_v1beta3_flextemplatesservice_launch_flex_template]