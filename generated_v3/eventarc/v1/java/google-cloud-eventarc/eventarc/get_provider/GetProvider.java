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

// [START eventarc_v1_eventarc_provider_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.eventarc.v1.EventarcClient;
import com.google.cloud.eventarc.v1.Provider;
import com.google.cloud.eventarc.v1.ProviderName;
import java.io.IOException;

public class GetProvider {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String providerId = "example-provider-id";
    getProvider(projectId, locationId, providerId);
  }

  public static void getProvider(String projectId, String locationId, String providerId)
      throws Exception {
    try (EventarcClient client = EventarcClient.create()) {
      String name = ProviderName.of(projectId, locationId, providerId).toString();

      Provider provider = client.getProvider(name);

      System.out.println("Retrieved provider: " + provider.getName());
      System.out.println("Display name: " + provider.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetProvider request failed for provider %s in location %s and project %s: %s",
              providerId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END eventarc_v1_eventarc_provider_get]