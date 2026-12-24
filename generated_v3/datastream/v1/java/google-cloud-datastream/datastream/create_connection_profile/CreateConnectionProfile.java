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

package com.google.cloud.datastream.v1;

// [START datastream_v1_datastream_connectionprofile_create]
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateConnectionProfile {

  public static void main(String[] args) throws Exception {
    String connectionProfileId = "example-connection-profile-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    createConnectionProfile(connectionProfileId, projectId, locationId);
  }

  public static void createConnectionProfile(
      String connectionProfileId, String projectId, String locationId) throws Exception {
    try (DatastreamClient client = DatastreamClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ConnectionProfile connectionProfile =
          ConnectionProfile.newBuilder()
              .setDisplayName("example-connection-profile")
              .setBigqueryProfile(BigQueryProfile.newBuilder().build())
              .build();

      // Initiate the long-running operation and wait for its completion
      ConnectionProfile response =
          client.createConnectionProfileAsync(parent, connectionProfile, connectionProfileId).get();

      System.out.println("Connection profile created: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateConnectionProfile request failed for connection profile "
              + connectionProfileId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: CreateConnectionProfile operation failed for connection profile "
              + connectionProfileId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: CreateConnectionProfile operation interrupted for connection profile "
              + connectionProfileId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: CreateConnectionProfile client creation failed for connection profile "
              + connectionProfileId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END datastream_v1_datastream_connectionprofile_create]