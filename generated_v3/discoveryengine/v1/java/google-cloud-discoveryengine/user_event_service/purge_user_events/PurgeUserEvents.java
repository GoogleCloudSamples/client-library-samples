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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_usereventservice_purge_user_events]
import com.google.cloud.discoveryengine.v1.PurgeUserEventsRequest;
import com.google.cloud.discoveryengine.v1.PurgeUserEventsResponse;
import com.google.cloud.discoveryengine.v1.UserEventServiceClient;
import java.io.IOException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class PurgeUserEvents {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String collectionId = "default_collection";
    String dataStoreId = "example-data-store-id";
    purgeUserEvents(projectId, collectionId, dataStoreId);
  }

  public static void purgeUserEvents(String projectId, String collectionId, String dataStoreId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (UserEventServiceClient client = UserEventServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/global/collections/%s/dataStores/%s",
              projectId, collectionId, dataStoreId);
      Instant now = Instant.now().truncatedTo(ChronoUnit.MILLIS);
      Instant startTime = now.minus(7, ChronoUnit.DAYS);
      String filter =
          String.format("eventTime > \"%s\" eventTime < \"%s\"", startTime, now);

      PurgeUserEventsRequest request =
          PurgeUserEventsRequest.newBuilder()
              .setParent(parent)
              .setFilter(filter)
              .build();

      // PurgeUserEvents is a long-running operation; wait for it to complete.
      PurgeUserEventsResponse response =
          client.purgeUserEventsAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Purged user events count: " + response.getPurgeCount());
    }
  }
}
// [END discoveryengine_v1_usereventservice_purge_user_events]