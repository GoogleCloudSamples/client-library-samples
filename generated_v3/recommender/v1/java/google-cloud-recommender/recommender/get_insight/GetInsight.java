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

// [START recommender_v1_recommender_insight_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.recommender.v1.Insight;
import com.google.cloud.recommender.v1.InsightName;
import com.google.cloud.recommender.v1.RecommenderClient;
import java.io.IOException;

public class GetInsight {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String insightTypeId = "example-insight_type_id";
    String insightId = "example-insight_id";
    getInsight(projectId, locationId, insightTypeId, insightId);
  }

  public static void getInsight(
      String projectId, String locationId, String insightTypeId, String insightId)
      throws Exception {
    // Initialize the RecommenderClient using Application Default Credentials (ADC).
    try (RecommenderClient client = RecommenderClient.create()) {
      String name = InsightName.of(projectId, locationId, insightTypeId, insightId).toString();

      Insight insight = client.getInsight(name);
      System.out.println("Insight name: " + insight.getName());
      System.out.println("Description: " + insight.getDescription());
      System.out.println("Severity: " + insight.getSeverity());
      System.out.println("State: " + insight.getStateInfo().getState());
    } catch (NotFoundException e) {
      System.err.println("Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetInsight request failed for insight %s in project %s and location %s: %s",
              insightId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END recommender_v1_recommender_insight_get]