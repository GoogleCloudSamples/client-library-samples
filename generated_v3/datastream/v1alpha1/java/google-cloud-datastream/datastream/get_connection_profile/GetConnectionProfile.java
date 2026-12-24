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

package com.google.cloud.datastream.v1alpha1;

// [START datastream_v1alpha1_datastream_connectionprofile_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.datastream.v1alpha1.ConnectionProfile;
import com.google.cloud.datastream.v1alpha1.ConnectionProfileName;
import com.google.cloud.datastream.v1alpha1.DatastreamClient;
import java.io.IOException;

public class GetConnectionProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String connectionProfileId = "example-connection-profile-id";
    getConnectionProfile(projectId, locationId, connectionProfileId);
  }

  public static void getConnectionProfile(
      String projectId, String locationId, String connectionProfileId) throws Exception {
    try (DatastreamClient client = DatastreamClient.create()) {
      String name =
          ConnectionProfileName.of(projectId, locationId, connectionProfileId).toString();
      ConnectionProfile connectionProfile = client.getConnectionProfile(name);

      System.out.println("Connection profile retrieved: " + connectionProfile.getName());
      System.out.println("Display name: " + connectionProfile.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetConnectionProfile request failed for connection profile "
              + connectionProfileId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create DatastreamClient: " + e.getMessage());
    }
  }
}
// [END datastream_v1alpha1_datastream_connectionprofile_get]