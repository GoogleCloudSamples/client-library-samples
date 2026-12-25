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

package com.google.cloud.recommender.v1beta1;

// [START recommender_v1beta1_recommender_recommendation_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.recommender.v1beta1.Recommendation;
import com.google.cloud.recommender.v1beta1.RecommendationName;
import com.google.cloud.recommender.v1beta1.RecommenderClient;
import java.io.IOException;

public class GetRecommendation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String recommenderId = "google.compute.instance.MachineTypeRecommender";
    String recommendationId = "example-recommendation-id";
    getRecommendation(projectId, locationId, recommenderId, recommendationId);
  }

  public static void getRecommendation(
      String projectId, String locationId, String recommenderId, String recommendationId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (RecommenderClient client = RecommenderClient.create()) {
      String name =
          RecommendationName.ofProjectLocationRecommenderRecommendationName(
                  projectId, locationId, recommenderId, recommendationId)
              .toString();

      Recommendation recommendation = client.getRecommendation(name);
      System.out.println("Retrieved recommendation: " + recommendation.getName());
      System.out.println("Description: " + recommendation.getDescription());
      System.out.println("Primary impact: " + recommendation.getPrimaryImpact().getCategory());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the recommendation exists and the identifier is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetRecommendation request failed for recommendation "
              + recommendationId
              + " in recommender "
              + recommenderId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END recommender_v1beta1_recommender_recommendation_get]