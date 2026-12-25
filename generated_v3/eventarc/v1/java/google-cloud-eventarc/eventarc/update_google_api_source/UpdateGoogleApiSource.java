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

// [START eventarc_v1_eventarc_googleapisource_update]
import com.google.cloud.eventarc.v1.EventarcClient;
import com.google.cloud.eventarc.v1.GoogleApiSource;
import com.google.cloud.eventarc.v1.GoogleApiSourceName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateGoogleApiSource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String googleApiSourceId = "example-google_api_source_id";
    updateGoogleApiSource(projectId, locationId, googleApiSourceId);
  }

  public static void updateGoogleApiSource(
      String projectId, String locationId, String googleApiSourceId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (EventarcClient client = EventarcClient.create()) {
      GoogleApiSource googleApiSource =
          GoogleApiSource.newBuilder()
              .setName(
                  GoogleApiSourceName.of(projectId, locationId, googleApiSourceId).toString())
              .setDisplayName("Updated Google API Source")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      GoogleApiSource response =
          client.updateGoogleApiSourceAsync(googleApiSource, updateMask).get(3, TimeUnit.MINUTES);
      System.out.println("Updated Google API Source: " + response.getName());
    }
  }
}
// [END eventarc_v1_eventarc_googleapisource_update]