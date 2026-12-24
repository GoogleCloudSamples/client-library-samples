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

package com.google.cloud.eventarc.v1;

// [START eventarc_v1_eventarc_googleapisource_create]
import com.google.cloud.eventarc.v1.EventarcClient;
import com.google.cloud.eventarc.v1.GoogleApiSource;

public class CreateGoogleApiSource {

  public static void main(String[] args) throws Exception {
    String googleApiSourceId = "example-google-api-source-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String messageBusId = "example-message-bus-id";
    createGoogleApiSource(googleApiSourceId, projectId, locationId, messageBusId);
  }

  /** Creates a Google API source in the specified project and location. */
  public static void createGoogleApiSource(
      String googleApiSourceId, String projectId, String locationId, String messageBusId)
      throws Exception {
    try (EventarcClient client = EventarcClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String destination =
          String.format(
              "projects/%s/locations/%s/messageBuses/%s", projectId, locationId, messageBusId);

      GoogleApiSource googleApiSource =
          GoogleApiSource.newBuilder().setDestination(destination).build();

      // Wait for the long-running operation to complete.
      GoogleApiSource response =
          client.createGoogleApiSourceAsync(parent, googleApiSource, googleApiSourceId).get();

      System.out.println("Created Google API source: " + response.getName());
    }
  }
}
// [END eventarc_v1_eventarc_googleapisource_create]