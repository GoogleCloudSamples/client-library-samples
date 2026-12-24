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

package com.google.cloud.retail.v2;

// [START retail_v2_usereventservice_import_user_events]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;
import java.util.concurrent.ExecutionException;

public class ImportUserEvents {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    importUserEvents(projectId, locationId, catalogId);
  }

  public static void importUserEvents(String projectId, String locationId, String catalogId)
      throws Exception {
    try (UserEventServiceClient client = UserEventServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();

      Instant now = Instant.now();
      Timestamp eventTime =
          Timestamp.newBuilder()
              .setSeconds(now.getEpochSecond())
              .setNanos(now.getNano())
              .build();

      UserEvent userEvent =
          UserEvent.newBuilder()
              .setEventType("home-page-view")
              .setVisitorId("example-visitor-id")
              .setEventTime(eventTime)
              .build();

      UserEventInlineSource inlineSource =
          UserEventInlineSource.newBuilder().addUserEvents(userEvent).build();

      UserEventInputConfig inputConfig =
          UserEventInputConfig.newBuilder().setUserEventInlineSource(inlineSource).build();

      ImportUserEventsRequest request =
          ImportUserEventsRequest.newBuilder()
              .setParent(parent)
              .setInputConfig(inputConfig)
              .build();

      // Wait for the long-running operation to complete.
      ImportUserEventsResponse response = client.importUserEventsAsync(request).get();

      System.out.println("Imported user events operation completed.");
      System.out.printf(
          "Joined events count: %d%n", response.getImportSummary().getJoinedEventsCount());
      System.out.printf(
          "Unjoined events count: %d%n", response.getImportSummary().getUnjoinedEventsCount());
    } catch (ApiException e) {
      System.err.println(
          "Error: ImportUserEvents operation failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " under project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_usereventservice_import_user_events]