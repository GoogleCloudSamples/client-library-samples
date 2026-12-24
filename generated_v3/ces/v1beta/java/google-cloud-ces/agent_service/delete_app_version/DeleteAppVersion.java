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

// [START ces_v1beta_agentservice_appversion_delete]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AppVersionName;
import com.google.cloud.ces.v1beta.DeleteAppVersionRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteAppVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String versionId = "example-version_id";
    deleteAppVersion(projectId, locationId, appId, versionId);
  }

  public static void deleteAppVersion(
      String projectId, String locationId, String appId, String versionId) throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String name = AppVersionName.of(projectId, locationId, appId, versionId).toString();
      DeleteAppVersionRequest request =
          DeleteAppVersionRequest.newBuilder().setName(name).build();

      client.deleteAppVersion(request);
      System.out.println("Deleted app version: " + name);
    }
  }
}
// [END ces_v1beta_agentservice_appversion_delete]