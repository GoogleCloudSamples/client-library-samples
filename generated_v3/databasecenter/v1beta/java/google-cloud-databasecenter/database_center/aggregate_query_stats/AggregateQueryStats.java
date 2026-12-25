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

package com.google.cloud.databasecenter.v1beta;

// [START databasecenter_v1beta_databasecenter_aggregate_query_stats]
import com.google.api.gax.rpc.ApiException;

public class AggregateQueryStats {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    aggregateQueryStats(projectId);
  }

  public static void aggregateQueryStats(String projectId) throws Exception {
    try (DatabaseCenterClient client = DatabaseCenterClient.create()) {
      String parent = String.format("projects/%s", projectId);
      AggregateQueryStatsRequest request =
          AggregateQueryStatsRequest.newBuilder()
              .setParent(parent)
              .build();

      DatabaseCenterClient.AggregateQueryStatsPagedResponse response =
          client.aggregateQueryStats(request);
      for (var queryStats : response.iterateAll()) {
        System.out.println("Query stats: " + queryStats);
      }
      System.out.println("Aggregated query stats retrieved successfully.");
    } catch (ApiException e) {
      System.err.println(
          "Error: AggregateQueryStats request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END databasecenter_v1beta_databasecenter_aggregate_query_stats]