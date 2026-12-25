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

// [START eventarc_v1_eventarc_googleapisource_delete]
import com.google.cloud.eventarc.v1.DeleteGoogleApiSourceRequest;
import com.google.cloud.eventarc.v1.EventarcClient;
import com.google.cloud.eventarc.v1.GoogleApiSource;
import com.google.cloud.eventarc.v1.GoogleApiSourceName;
import java.util.concurrent.TimeUnit;

public class DeleteGoogleApiSource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String googleApiSourceId = "example-google-api-source-id";
    deleteGoogleApiSource(projectId, locationId, googleApiSourceId);
  }

  public static void deleteGoogleApiSource(
      String projectId, String locationId, String googleApiSourceId) throws Exception {
    try (EventarcClient client = EventarcClient.create()) {
      String name = GoogleApiSourceName.of(projectId, locationId, googleApiSourceId).toString();

      DeleteGoogleApiSourceRequest request =
          DeleteGoogleApiSourceRequest.newBuilder().setName(name).build();

      // DeleteGoogleApiSource is a long-running operation; wait for it to complete.
      GoogleApiSource response = client.deleteGoogleApiSourceAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted Google API source: " + response.getName());
    }
  }
}
// [END eventarc_v1_eventarc_googleapisource_delete]