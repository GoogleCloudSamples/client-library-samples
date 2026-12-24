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

package com.google.cloud.dlp.v2;

// [START dlp_v2_dlpservice_connection_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dlp.v2.DlpServiceClient;
import com.google.privacy.dlp.v2.Connection;
import com.google.privacy.dlp.v2.GetConnectionRequest;

public class GetConnection {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String connectionId = "example-connection_id";
    getConnection(projectId, locationId, connectionId);
  }

  public static void getConnection(String projectId, String locationId, String connectionId)
      throws Exception {
    try (DlpServiceClient client = DlpServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/connections/%s", projectId, locationId, connectionId);

      GetConnectionRequest request = GetConnectionRequest.newBuilder().setName(name).build();
      Connection response = client.getConnection(request);

      System.out.println("Connection retrieved: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetConnection request failed for connection "
              + connectionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dlp_v2_dlpservice_connection_get]