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

// [START ces_v1_agentservice_changelogs_list]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.Changelog;
import com.google.cloud.ces.v1.ListChangelogsRequest;

public class ListChangelogs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    listChangelogs(projectId, locationId, appId);
  }

  /** Lists changelogs for the specified app. */
  public static void listChangelogs(String projectId, String locationId, String appId)
      throws Exception {
    // Initialize HTTP/JSON client that will be automatically closed after use.
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      ListChangelogsRequest request =
          ListChangelogsRequest.newBuilder().setParent(parent).build();

      for (Changelog changelog : client.listChangelogs(request).iterateAll()) {
        System.out.printf(
            "Changelog ID: %s, Display Name: %s, Creation Date: %s, Action: %s, Author: %s,"
                + " Resource Type: %s%n",
            changelog.getName(),
            changelog.getDisplayName(),
            changelog.getCreateTime(),
            changelog.getAction(),
            changelog.getAuthor(),
            changelog.getResourceType());
      }
    }
  }
}
// [END ces_v1_agentservice_changelogs_list]