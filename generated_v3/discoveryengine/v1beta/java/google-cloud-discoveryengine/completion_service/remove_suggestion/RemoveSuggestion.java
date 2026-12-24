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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_completionservice_remove_suggestion]
import com.google.cloud.discoveryengine.v1beta.CompletionServiceClient;
import com.google.cloud.discoveryengine.v1beta.RemoveSuggestionRequest;
import com.google.cloud.discoveryengine.v1beta.RemoveSuggestionResponse;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;

public class RemoveSuggestion {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String engineId = "example-engine-id";
    String locationId = "example-location-id";
    String userPseudoId = "example-user-pseudo-id";
    String collectionId = "example-collection-id";
    String searchHistorySuggestion = "example-search-history-suggestion";
    removeSuggestion(
        projectId, engineId, locationId, userPseudoId, collectionId, searchHistorySuggestion);
  }

  public static void removeSuggestion(
      String projectId,
      String engineId,
      String locationId,
      String userPseudoId,
      String collectionId,
      String searchHistorySuggestion)
      throws IOException {
    try (CompletionServiceClient client = CompletionServiceClient.create()) {
      Timestamp removeTime =
          Timestamp.newBuilder()
              .setSeconds(Instant.now().getEpochSecond())
              .setNanos(Instant.now().getNano())
              .build();
      String completionConfig =
          String.format(
              "projects/%s/locations/%s/collections/%s/engines/%s/completionConfig",
              projectId, locationId, collectionId, engineId);

      RemoveSuggestionRequest request =
          RemoveSuggestionRequest.newBuilder()
              .setCompletionConfig(completionConfig)
              .setUserPseudoId(userPseudoId)
              .setSearchHistorySuggestion(searchHistorySuggestion)
              .setRemoveTime(removeTime)
              .build();

      RemoveSuggestionResponse response = client.removeSuggestion(request);
      System.out.println("Removed suggestion: " + searchHistorySuggestion);
      System.out.println("Response: " + response);
    }
  }
}
// [END discoveryengine_v1beta_completionservice_remove_suggestion]