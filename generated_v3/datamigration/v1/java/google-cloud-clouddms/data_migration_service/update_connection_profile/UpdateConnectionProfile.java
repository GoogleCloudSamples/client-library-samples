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

package com.google.cloud.clouddms.v1;

// [START datamigration_v1_datamigrationservice_connectionprofile_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.clouddms.v1.ConnectionProfile;
import com.google.cloud.clouddms.v1.ConnectionProfileName;
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateConnectionProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String connectionProfileId = "example-connection_profile_id";
    updateConnectionProfile(projectId, locationId, connectionProfileId);
  }

  public static void updateConnectionProfile(
      String projectId, String locationId, String connectionProfileId) throws Exception {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();
      ConnectionProfile connectionProfile =
          ConnectionProfile.newBuilder()
              .setName(ConnectionProfileName.format(projectId, locationId, connectionProfileId))
              .setDisplayName("Updated Connection Profile")
              .build();

      ConnectionProfile response =
          client
              .updateConnectionProfileAsync(connectionProfile, updateMask)
              .get(5, TimeUnit.MINUTES);
      System.out.println("Updated connection profile: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateConnectionProfile request failed for connection profile "
              + connectionProfileId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END datamigration_v1_datamigrationservice_connectionprofile_update]