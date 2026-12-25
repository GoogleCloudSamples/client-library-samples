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

// [START ces_v1_agentservice_changelog_get]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.Changelog;
import com.google.cloud.ces.v1.GetChangelogRequest;

public class GetChangelog {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String changelogId = "example-changelog-id";
    getChangelog(projectId, locationId, appId, changelogId);
  }

  /** Retrieves a changelog entry for a CES app. */
  public static void getChangelog(
      String projectId, String locationId, String appId, String changelogId) throws Exception {
    // Initialize the client using HTTP/JSON transport and Application Default Credentials (ADC).
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/changelogs/%s",
              projectId, locationId, appId, changelogId);

      GetChangelogRequest request = GetChangelogRequest.newBuilder().setName(name).build();

      Changelog response = client.getChangelog(request);
      System.out.println("Retrieved changelog: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println("Creation Date: " + response.getCreateTime().getSeconds());
      }
      System.out.println("Action: " + response.getAction());
      System.out.println("Author: " + response.getAuthor());
      System.out.println("Resource Type: " + response.getResourceType());
    }
  }
}
// [END ces_v1_agentservice_changelog_get]