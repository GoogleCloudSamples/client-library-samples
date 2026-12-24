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

// [START ces_v1beta_agentservice_appversions_list]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.cloud.ces.v1beta.AppVersion;
import java.time.Instant;

public class ListAppVersions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project";
    String locationId = "us";
    String appId = "example-app";
    listAppVersions(projectId, locationId, appId);
  }

  /** Lists all app versions in a CES app. */
  public static void listAppVersions(String projectId, String locationId, String appId)
      throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      for (AppVersion appVersion : client.listAppVersions(parent).iterateAll()) {
        System.out.println("App version ID: " + appVersion.getName());
        System.out.println("Display name: " + appVersion.getDisplayName());
        if (appVersion.hasCreateTime()) {
          Instant createTime =
              Instant.ofEpochSecond(
                  appVersion.getCreateTime().getSeconds(),
                  appVersion.getCreateTime().getNanos());
          System.out.println("Creation date: " + createTime);
        }
        System.out.println("Creator: " + appVersion.getCreator());
        System.out.println("Description: " + appVersion.getDescription());
      }
    }
  }
}
// [END ces_v1beta_agentservice_appversions_list]