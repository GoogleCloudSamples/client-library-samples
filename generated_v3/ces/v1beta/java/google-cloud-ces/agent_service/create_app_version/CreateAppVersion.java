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

// [START ces_v1beta_agentservice_appversion_create]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AppVersion;
import com.google.cloud.ces.v1beta.CreateAppVersionRequest;

public class CreateAppVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project";
    String locationId = "us";
    String appId = "example-app";
    String appVersionId = "example-app-version";
    createAppVersion(projectId, locationId, appId, appVersionId);
  }

  /** Creates an app version snapshot for a Customer Engagement Suite (CES) app. */
  public static void createAppVersion(
      String projectId, String locationId, String appId, String appVersionId) throws Exception {
    // Initialize the client that manages Customer Engagement Suite (CES) apps and versions.
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      AppVersion appVersion =
          AppVersion.newBuilder()
              .setDisplayName("v1.0 Release")
              .setDescription("Production release snapshot")
              .build();

      CreateAppVersionRequest.Builder requestBuilder =
          CreateAppVersionRequest.newBuilder().setParent(parent).setAppVersion(appVersion);
      if (appVersionId != null && !appVersionId.isEmpty()) {
        requestBuilder.setAppVersionId(appVersionId);
      }

      AppVersion response = client.createAppVersion(requestBuilder.build());
      System.out.println("Created app version: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println("Creation Date: " + response.getCreateTime());
      }
      System.out.println("Creator: " + response.getCreator());
      System.out.println("Description: " + response.getDescription());
      System.out.println("ETag: " + response.getEtag());
    }
  }
}
// [END ces_v1beta_agentservice_appversion_create]