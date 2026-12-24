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

// [START retail_v2beta_usereventservice_write_user_event]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.CatalogName;
import com.google.cloud.retail.v2beta.UserEvent;
import com.google.cloud.retail.v2beta.UserEventServiceClient;
import com.google.cloud.retail.v2beta.WriteUserEventRequest;
import java.io.IOException;

public class WriteUserEvent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    writeUserEvent(projectId, locationId, catalogId);
  }

  public static void writeUserEvent(String projectId, String locationId, String catalogId)
      throws Exception {
    try (UserEventServiceClient client = UserEventServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();
      UserEvent userEvent =
          UserEvent.newBuilder()
              .setEventType("home-page-view")
              .setVisitorId("visitor-1")
              .build();

      WriteUserEventRequest request =
          WriteUserEventRequest.newBuilder()
              .setParent(parent)
              .setUserEvent(userEvent)
              .build();

      UserEvent response = client.writeUserEvent(request);
      System.out.println("User event written: " + response.getEventType());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: WriteUserEvent request failed for catalog %s in location %s, project %s: %s",
              catalogId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize UserEventServiceClient for catalog %s in location %s, project %s: %s",
              catalogId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END retail_v2beta_usereventservice_write_user_event]