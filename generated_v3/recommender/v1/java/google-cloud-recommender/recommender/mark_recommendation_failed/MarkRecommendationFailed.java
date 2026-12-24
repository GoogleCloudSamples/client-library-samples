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

package com.google.cloud.recommender.v1;

// [START recommender_v1_recommender_mark_recommendation_failed]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.recommender.v1.Recommendation;
import com.google.cloud.recommender.v1.RecommendationName;
import com.google.cloud.recommender.v1.RecommenderClient;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

public class MarkRecommendationFailed {

  public static void main(String[] args) {
    String projectId = args.length > 0 ? args[0] : "example-project-id";
    String locationId = args.length > 1 ? args[1] : "example-location-id";
    String recommenderId = args.length > 2 ? args[2] : "example-recommender-id";
    String recommendationId = args.length > 3 ? args[3] : "example-recommendation-id";
    markRecommendationFailed(projectId, locationId, recommenderId, recommendationId);
  }

  public static void markRecommendationFailed(
      String projectId, String locationId, String recommenderId, String recommendationId) {
    try (RecommenderClient client = RecommenderClient.create()) {
      String name =
          RecommendationName.of(projectId, locationId, recommenderId, recommendationId).toString();
      // Retrieve the latest etag from the recommendation to satisfy optimistic locking
      String etag = client.getRecommendation(name).getEtag();
      // Record failure details in the recommendation metadata
      Map<String, String> stateMetadata =
          Collections.singletonMap("failure_reason", "execution_error");

      Recommendation response = client.markRecommendationFailed(name, stateMetadata, etag);
      System.out.println("Marked recommendation: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the recommendation exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: MarkRecommendationFailed request failed for recommendation "
              + recommendationId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create RecommenderClient: " + e.getMessage());
    }
  }
}
// [END recommender_v1_recommender_mark_recommendation_failed]