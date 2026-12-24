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

package com.google.cloud.gkehub.v1;

// [START gkehub_v1_gkehub_fleets_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.gkehub.v1.Fleet;
import com.google.cloud.gkehub.v1.GkeHubClient;
import java.io.IOException;

public class ListFleets {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    listFleets(projectId, locationId);
  }

  public static void listFleets(String projectId, String locationId) throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (Fleet fleet : client.listFleets(parent).iterateAll()) {
        System.out.println("Fleet: " + fleet.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListFleets request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create GkeHubClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END gkehub_v1_gkehub_fleets_list]