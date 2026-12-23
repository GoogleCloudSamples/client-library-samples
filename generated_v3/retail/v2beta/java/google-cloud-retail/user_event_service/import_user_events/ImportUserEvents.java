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

package com.google.cloud.retail.v2beta;

// [START retail_v2beta_usereventservice_import_user_events]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.ImportUserEventsRequest;
import com.google.cloud.retail.v2beta.ImportUserEventsResponse;
import com.google.cloud.retail.v2beta.UserEvent;
import com.google.cloud.retail.v2beta.UserEventInlineSource;
import com.google.cloud.retail.v2beta.UserEventInputConfig;
import com.google.cloud.retail.v2beta.UserEventServiceClient;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ImportUserEvents {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    importUserEvents(projectId, locationId, catalogId);
  }

  public static void importUserEvents(String projectId, String locationId, String catalogId)
      throws Exception {
    try (UserEventServiceClient client = UserEventServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);

      // Construct an inline user event payload with the current timestamp
      Instant now = Instant.now();
      Timestamp eventTime =
          Timestamp.newBuilder()
              .setSeconds(now.getEpochSecond())
              .setNanos(now.getNano())
              .build();

      UserEvent userEvent =
          UserEvent.newBuilder()
              .setEventType("home-page-view")
              .setVisitorId("visitor_1")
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

      // Initiate the long-running import operation and wait for completion
      ImportUserEventsResponse response =
          client.importUserEventsAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Import operation completed successfully.");
      if (response.hasImportSummary()) {
        System.out.println(
            "Joined events count: " + response.getImportSummary().getJoinedEventsCount());
        System.out.println(
            "Unjoined events count: " + response.getImportSummary().getUnjoinedEventsCount());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ImportUserEvents request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof ApiException) {
        ApiException apiException = (ApiException) e.getCause();
        System.err.println(
            "Error: ImportUserEvents operation failed for catalog "
                + catalogId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + apiException.getMessage());
      } else {
        System.err.println(
            "Error: ImportUserEvents execution failed for catalog "
                + catalogId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    }
  }
}
// [END retail_v2beta_usereventservice_import_user_events]