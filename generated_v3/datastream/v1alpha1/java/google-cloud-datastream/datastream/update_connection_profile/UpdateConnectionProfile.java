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

// [START datastream_v1alpha1_datastream_connectionprofile_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.datastream.v1alpha1.ConnectionProfile;
import com.google.cloud.datastream.v1alpha1.ConnectionProfileName;
import com.google.cloud.datastream.v1alpha1.DatastreamClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateConnectionProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String connectionProfileId = "example-connection_profile_id";
    updateConnectionProfile(projectId, locationId, connectionProfileId);
  }

  public static void updateConnectionProfile(
      String projectId, String locationId, String connectionProfileId) throws Exception {
    try (DatastreamClient client = DatastreamClient.create()) {
      ConnectionProfile connectionProfile =
          ConnectionProfile.newBuilder()
              .setName(
                  ConnectionProfileName.of(projectId, locationId, connectionProfileId).toString())
              .setDisplayName("Updated Connection Profile")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      ConnectionProfile response =
          client.updateConnectionProfileAsync(connectionProfile, updateMask).get();
      System.out.println("Updated connection profile: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the connection profile exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateConnectionProfile failed for connection profile %s in project %s and"
                  + " location %s: %s",
              connectionProfileId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println("Error: Operation was interrupted: " + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: Operation execution failed for connection profile %s in project %s and"
                  + " location %s: %s",
              connectionProfileId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create Datastream client: " + e.getMessage());
    }
  }
}
// [END datastream_v1alpha1_datastream_connectionprofile_update]