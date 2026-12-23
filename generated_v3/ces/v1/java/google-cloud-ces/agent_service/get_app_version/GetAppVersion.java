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

package com.google.cloud.ces.v1;

// [START ces_v1_agentservice_appversion_get]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AppVersion;
import com.google.cloud.ces.v1.AppVersionName;

public class GetAppVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String versionId = "example-version_id";
    getAppVersion(projectId, locationId, appId, versionId);
  }

  public static void getAppVersion(
      String projectId, String locationId, String appId, String versionId) throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String name = AppVersionName.of(projectId, locationId, appId, versionId).toString();

      AppVersion response = client.getAppVersion(name);
      System.out.println("Retrieved app version: " + response.getName());
    }
  }
}
// [END ces_v1_agentservice_appversion_get]