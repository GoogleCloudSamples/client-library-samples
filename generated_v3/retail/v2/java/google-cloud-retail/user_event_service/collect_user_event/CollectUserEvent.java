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

// [START retail_v2_usereventservice_collect_user_event]
import com.google.api.HttpBody;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.CatalogName;
import com.google.cloud.retail.v2.CollectUserEventRequest;
import com.google.cloud.retail.v2.UserEventServiceClient;
import java.io.IOException;

public class CollectUserEvent {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    collectUserEvent(projectId, locationId, catalogId);
  }

  public static void collectUserEvent(String projectId, String locationId, String catalogId) {
    try (UserEventServiceClient client = UserEventServiceClient.create()) {
      String userEvent =
          "{\"eventType\":\"home-page-view\",\"visitorId\":\"example-visitor-id\"}";
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();

      CollectUserEventRequest request =
          CollectUserEventRequest.newBuilder()
              .setParent(parent)
              .setUserEvent(userEvent)
              .build();

      HttpBody response = client.collectUserEvent(request);
      System.out.println("User event collected successfully: " + response.getContentType());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CollectUserEvent request failed for catalog %s in location %s, project %s: %s",
              catalogId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create UserEventServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2_usereventservice_collect_user_event]